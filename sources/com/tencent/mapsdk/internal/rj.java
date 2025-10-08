package com.tencent.mapsdk.internal;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.Pair;
import com.tencent.map.lib.models.MarkerInfo;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.cc;
import com.tencent.mapsdk.internal.ce;
import com.tencent.mapsdk.internal.hq;
import com.tencent.mapsdk.internal.v;
import com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptor;
import com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptorFactory;
import com.tencent.tencentmap.mapsdk.maps.model.CameraPosition;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.VisibleRegion;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public final class rj implements ce {

    /* renamed from: b */
    private static final String f32611b = "PromoteImageLayer";

    /* renamed from: a */
    final Map<cc, Long> f32612a = new ConcurrentHashMap();

    /* renamed from: c */
    private boolean f32613c;

    /* renamed from: d */
    private CameraPosition f32614d;

    /* renamed from: e */
    private final cd f32615e;

    public rj(cd cdVar) {
        this.f32615e = cdVar;
    }

    private long b(cc ccVar) {
        bd bdVar = (bd) this.f32615e.getMapContext();
        Long l16 = this.f32612a.get(ccVar);
        if (l16 == null || l16.longValue() == 0) {
            return 0L;
        }
        LatLng latLngB = ccVar.b();
        BitmapDescriptor bitmapDescriptorB = ccVar.b(this.f32613c);
        bdVar.i().a(l16.longValue(), new MarkerInfo(latLngB.latitude, latLngB.longitude, bitmapDescriptorB.getBDId()).displayLevel(2).iconWidth(bitmapDescriptorB.getWidth()).iconHeight(bitmapDescriptorB.getHeight()).minScaleLevel(ccVar.d().f31011b).maxScaleLevel(ccVar.d().f31012c).interactive(false).priority(ccVar.c()));
        return l16.longValue();
    }

    private void c(cc ccVar) {
        bd bdVar = (bd) this.f32615e.getMapContext();
        Long lRemove = this.f32612a.remove(ccVar);
        if (lRemove == null || lRemove.longValue() == 0) {
            return;
        }
        bdVar.i().b(lRemove.longValue());
    }

    @Override // com.tencent.mapsdk.internal.ce
    public final void a() {
        LogUtil.b(f32611b, "initLayer ");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mapsdk.internal.ce
    public final void a(CameraPosition cameraPosition, boolean z16) {
        this.f32613c = z16;
        this.f32614d = cameraPosition;
        bd bdVar = (bd) this.f32615e.getMapContext();
        hg hgVar = ((bn) bdVar).f30440e;
        VisibleRegion visibleRegion = bdVar.d().getMap().getProjection().getVisibleRegion();
        HashSet hashSet = new HashSet();
        hashSet.add(y.c(visibleRegion.farLeft));
        hashSet.add(y.c(visibleRegion.farRight));
        hashSet.add(y.c(visibleRegion.nearRight));
        hashSet.add(y.c(visibleRegion.nearLeft));
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            v.c cVar = (v.c) it.next();
            List<cc> listA = this.f32615e.d().a(cVar.f33861a, cVar.f33862b, cVar.f33863c);
            if (listA != null) {
                for (cc ccVar : listA) {
                    cc.a aVarG = ccVar.g();
                    cc.a aVar = cc.a.ADD;
                    if (aVarG == aVar && ccVar.d().a((int) cameraPosition.zoom) && visibleRegion.latLngBounds.contains(ccVar.b())) {
                        hgVar.r().a(ccVar.a());
                        ccVar.a(cc.a.SHOWING);
                    } else if (ccVar.g() == cc.a.SHOWING && (!visibleRegion.latLngBounds.contains(ccVar.b()) || !ccVar.d().a((int) cameraPosition.zoom))) {
                        ccVar.a(aVar);
                    }
                }
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.ce
    public final void c() {
        LogUtil.b(f32611b, "destroyLayer ");
        bd bdVar = (bd) this.f32615e.getMapContext();
        for (Long l16 : this.f32612a.values()) {
            if (l16 != null && l16.longValue() != 0) {
                bdVar.i().b(l16.longValue());
            }
        }
        this.f32612a.clear();
    }

    /* renamed from: com.tencent.mapsdk.internal.rj$1 */
    public class AnonymousClass1 extends hq.h<cc, ce.b> {

        /* renamed from: b */
        int f32616b;

        public AnonymousClass1() {
        }

        @Override // com.tencent.mapsdk.internal.hq.h
        public final /* synthetic */ ce.b a(cc ccVar) {
            cc ccVar2 = ccVar;
            ce.b bVar = new ce.b();
            bVar.f30565c = ccVar2.g() == cc.a.SHOWING;
            bVar.f30564b = ccVar2.b();
            Long l16 = rj.this.f32612a.get(ccVar2);
            int i16 = this.f32616b;
            this.f32616b = i16 + 1;
            bVar.f30566d = i16;
            if (l16 == null) {
                return null;
            }
            bVar.f30563a = l16.longValue();
            return bVar;
        }

        /* renamed from: a */
        private ce.b a2(cc ccVar) {
            ce.b bVar = new ce.b();
            bVar.f30565c = ccVar.g() == cc.a.SHOWING;
            bVar.f30564b = ccVar.b();
            Long l16 = rj.this.f32612a.get(ccVar);
            int i16 = this.f32616b;
            this.f32616b = i16 + 1;
            bVar.f30566d = i16;
            if (l16 == null) {
                return null;
            }
            bVar.f30563a = l16.longValue();
            return bVar;
        }
    }

    @Override // com.tencent.mapsdk.internal.ce
    public final List<ce.b> b() {
        return hq.a((Iterable) this.f32612a.keySet(), (hq.h) new hq.h<cc, ce.b>() { // from class: com.tencent.mapsdk.internal.rj.1

            /* renamed from: b */
            int f32616b;

            public AnonymousClass1() {
            }

            @Override // com.tencent.mapsdk.internal.hq.h
            public final /* synthetic */ ce.b a(cc ccVar) {
                cc ccVar2 = ccVar;
                ce.b bVar = new ce.b();
                bVar.f30565c = ccVar2.g() == cc.a.SHOWING;
                bVar.f30564b = ccVar2.b();
                Long l16 = rj.this.f32612a.get(ccVar2);
                int i16 = this.f32616b;
                this.f32616b = i16 + 1;
                bVar.f30566d = i16;
                if (l16 == null) {
                    return null;
                }
                bVar.f30563a = l16.longValue();
                return bVar;
            }

            /* renamed from: a */
            private ce.b a2(cc ccVar) {
                ce.b bVar = new ce.b();
                bVar.f30565c = ccVar.g() == cc.a.SHOWING;
                bVar.f30564b = ccVar.b();
                Long l16 = rj.this.f32612a.get(ccVar);
                int i16 = this.f32616b;
                this.f32616b = i16 + 1;
                bVar.f30566d = i16;
                if (l16 == null) {
                    return null;
                }
                bVar.f30563a = l16.longValue();
                return bVar;
            }
        });
    }

    @Override // com.tencent.mapsdk.internal.ce
    public final BitmapDescriptor a(cc ccVar, byte[] bArr, boolean z16, boolean z17) {
        float fO = hn.o() * 4.0f;
        float fO2 = hn.o() * 1.5f;
        Pair<Integer, Integer> pairE = ccVar.e();
        float fIntValue = ((Integer) pairE.first).intValue() * hn.o();
        float fIntValue2 = ((Integer) pairE.second).intValue() * hn.o();
        float f16 = fO * 2.0f;
        float f17 = fIntValue + f16;
        float f18 = f16 + fIntValue2;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) f17, (int) f18, Bitmap.Config.ARGB_8888);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, new BitmapFactory.Options());
        float width = bitmapDecodeByteArray.getWidth();
        float height = bitmapDecodeByteArray.getHeight();
        float f19 = fO2 + fO;
        RectF rectF = new RectF(f19, f19, (f17 - fO2) - fO, (f18 - fO2) - fO);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        float f26 = fIntValue / 4.0f;
        float f27 = fIntValue2 / 4.0f;
        Paint paint = new Paint(1);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmapDecodeByteArray, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, width, height), rectF, Matrix.ScaleToFit.CENTER);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(0);
        paint2.setShadowLayer(fO, 0.0f, 0.0f, hn.p());
        canvas.drawRoundRect(rectF, f26, f27, paint2);
        canvas.drawRoundRect(rectF, f26, f27, paint);
        Paint paint3 = new Paint(1);
        paint3.setColor(z16 ? 2130706432 : -1);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(fO2);
        RectF rectF2 = new RectF(rectF);
        float f28 = fO2 / 2.0f;
        rectF2.inset(f28, f28);
        canvas.drawRoundRect(rectF2, f26 - f28, f27 - f28, paint3);
        if (z17) {
            Paint paint4 = new Paint(1);
            paint4.setColor(1056964608);
            paint4.setStyle(Paint.Style.FILL);
            canvas.drawRoundRect(rectF, f26, f27, paint4);
        }
        return BitmapDescriptorFactory.fromBitmap(this.f32615e.getMapContext(), bitmapCreateBitmap);
    }

    private long a(cc ccVar) {
        bd bdVar = (bd) this.f32615e.getMapContext();
        LatLng latLngB = ccVar.b();
        BitmapDescriptor bitmapDescriptorB = ccVar.b(this.f32613c);
        long jA = bdVar.i().a(new MarkerInfo(latLngB.latitude, latLngB.longitude, bitmapDescriptorB.getBDId()).displayLevel(2).iconWidth(bitmapDescriptorB.getWidth()).iconHeight(bitmapDescriptorB.getHeight()).minScaleLevel(ccVar.d().f31011b).maxScaleLevel(ccVar.d().f31012c).interactive(false).priority(ccVar.c()));
        this.f32612a.put(ccVar, Long.valueOf(jA));
        return jA;
    }

    @Override // com.tencent.mapsdk.internal.cg.a
    public final void a(Set<cc> set, Set<cc> set2, Set<cc> set3) {
        cc ccVar;
        long j16;
        long jLongValue;
        LogUtil.b(f32611b, "onHandleSearch... add_ids:" + set + " update_ids:" + set2 + " remove_ids:" + set3);
        long j17 = 0;
        if (set3 != null && set3.size() > 0) {
            for (cc ccVar2 : set3) {
                if (ccVar2.g() == cc.a.WILL_REMOVE) {
                    bd bdVar = (bd) this.f32615e.getMapContext();
                    Long lRemove = this.f32612a.remove(ccVar2);
                    if (lRemove != null && lRemove.longValue() != 0) {
                        bdVar.i().b(lRemove.longValue());
                    }
                    ccVar2.a(cc.a.REMOVE);
                }
            }
        }
        if (set2 != null && set2.size() > 0) {
            for (cc ccVar3 : set2) {
                if (ccVar3.g() == cc.a.WILL_UPDATE) {
                    bd bdVar2 = (bd) this.f32615e.getMapContext();
                    Long l16 = this.f32612a.get(ccVar3);
                    if (l16 == null || l16.longValue() == j17) {
                        ccVar = ccVar3;
                        j16 = 0;
                        jLongValue = 0;
                    } else {
                        LatLng latLngB = ccVar3.b();
                        BitmapDescriptor bitmapDescriptorB = ccVar3.b(this.f32613c);
                        ccVar = ccVar3;
                        bdVar2.i().a(l16.longValue(), new MarkerInfo(latLngB.latitude, latLngB.longitude, bitmapDescriptorB.getBDId()).displayLevel(2).iconWidth(bitmapDescriptorB.getWidth()).iconHeight(bitmapDescriptorB.getHeight()).minScaleLevel(ccVar.d().f31011b).maxScaleLevel(ccVar.d().f31012c).interactive(false).priority(ccVar.c()));
                        jLongValue = l16.longValue();
                        j16 = 0;
                    }
                    if (jLongValue > j16) {
                        ccVar.a(cc.a.ADD);
                    }
                }
                j17 = 0;
            }
        }
        if (set != null && set.size() > 0) {
            for (cc ccVar4 : set) {
                if (ccVar4.g() == cc.a.WILL_ADD) {
                    bd bdVar3 = (bd) this.f32615e.getMapContext();
                    LatLng latLngB2 = ccVar4.b();
                    BitmapDescriptor bitmapDescriptorB2 = ccVar4.b(this.f32613c);
                    long jA = bdVar3.i().a(new MarkerInfo(latLngB2.latitude, latLngB2.longitude, bitmapDescriptorB2.getBDId()).displayLevel(2).iconWidth(bitmapDescriptorB2.getWidth()).iconHeight(bitmapDescriptorB2.getHeight()).minScaleLevel(ccVar4.d().f31011b).maxScaleLevel(ccVar4.d().f31012c).interactive(false).priority(ccVar4.c()));
                    this.f32612a.put(ccVar4, Long.valueOf(jA));
                    if (jA > 0) {
                        ccVar4.a(cc.a.ADD);
                    }
                }
            }
        }
        a(this.f32614d, this.f32613c);
    }
}
