package com.tencent.mapsdk.internal;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.engine.jni.models.TappedElement;
import com.tencent.mapsdk.internal.kp;
import com.tencent.mapsdk.internal.qa;
import com.tencent.mapsdk.internal.sj;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.TencentMapContext;
import com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptorFactory;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.Marker;
import com.tencent.tencentmap.mapsdk.maps.model.MarkerOptions;
import com.tencent.tencentmap.mapsdk.maps.model.VectorOverlay;
import java.lang.reflect.ParameterizedType;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes11.dex */
public final class bi implements bb, qa.a, sj.c {

    /* renamed from: a, reason: collision with root package name */
    public final bd f30399a;

    /* renamed from: b, reason: collision with root package name */
    kp.a f30400b;

    /* renamed from: c, reason: collision with root package name */
    public final bh f30401c;

    /* renamed from: d, reason: collision with root package name */
    public fa f30402d;

    /* renamed from: f, reason: collision with root package name */
    int f30404f;

    /* renamed from: i, reason: collision with root package name */
    private Marker f30407i;

    /* renamed from: j, reason: collision with root package name */
    private Marker f30408j;

    /* renamed from: k, reason: collision with root package name */
    private Marker f30409k;

    /* renamed from: g, reason: collision with root package name */
    private Marker f30405g = null;

    /* renamed from: h, reason: collision with root package name */
    private boolean f30406h = false;

    /* renamed from: e, reason: collision with root package name */
    public final Map<Class<? extends ni>, nh<?>> f30403e = new ConcurrentHashMap();

    public bi(bh bhVar, bd bdVar) {
        this.f30404f = -1;
        this.f30399a = bdVar;
        this.f30401c = bhVar;
        this.f30404f = ((ne) bdVar).N;
    }

    private void d(ez ezVar) {
        a(ezVar);
    }

    private void e(ez ezVar) {
        a(ezVar);
    }

    private void f(ez ezVar) {
        a(ezVar);
    }

    private void c(ez ezVar) {
        a(ezVar);
    }

    private bh d() {
        return this.f30401c;
    }

    private void e() {
        Collection<nh<?>> collectionValues = this.f30403e.values();
        if (collectionValues.isEmpty()) {
            return;
        }
        Iterator<nh<?>> it = collectionValues.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
    }

    private boolean f() {
        nh<?> nhVar = this.f30403e.get(nr.class);
        if (nhVar != null) {
            return nhVar.f();
        }
        return false;
    }

    public final void b(ez ezVar) {
        be beVar = this.f30401c.f30393j;
        if (ezVar != null) {
            synchronized (beVar.f30316a) {
                beVar.f30316a.remove(ezVar);
                beVar.f30317b.add(ezVar);
            }
        }
    }

    public final void a(ez ezVar) {
        bh bhVar = this.f30401c;
        be beVar = bhVar.f30393j;
        synchronized (beVar.f30316a) {
            if (!beVar.f30316a.contains(ezVar)) {
                beVar.f30316a.add(ezVar);
            }
        }
        if (ezVar instanceof ev) {
            bhVar.a((ev) ezVar);
        }
    }

    @Override // com.tencent.mapsdk.internal.sj.c
    public final void c() {
        Marker marker = this.f30408j;
        if (marker != null) {
            marker.setVisible(true);
        }
        Marker marker2 = this.f30407i;
        if (marker2 != null) {
            marker2.setVisible(true);
        }
    }

    private boolean b(float f16, float f17) {
        TappedElement tappedElementA = this.f30399a.i().a(f16, f17);
        return tappedElementA != null && tappedElementA.type == 6;
    }

    public final void b() {
        Collection<nh<?>> collectionValues = this.f30403e.values();
        if (!collectionValues.isEmpty()) {
            Iterator<nh<?>> it = collectionValues.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
        this.f30406h = false;
        this.f30405g = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <O extends ni, L extends ng<O>> L a(O o16) {
        bd bdVar = this.f30399a;
        if (o16 == null || bdVar == null) {
            return null;
        }
        nh<?> nqVar = this.f30403e.get(o16.getClass());
        if (nqVar == null) {
            if (o16.getClass() == oe.class) {
                nqVar = new od(bdVar.i());
            } else if (o16.getClass() == np.class) {
                nqVar = new no(bdVar.i());
            } else if (o16.getClass() == nl.class) {
                nqVar = new nm(bdVar.i());
            } else if (o16.getClass() == nv.class) {
                nqVar = new nu(bdVar.i());
            } else if (o16.getClass() == ny.class) {
                nqVar = new nx(bdVar.i());
            } else if (o16.getClass() == ob.class) {
                nqVar = new nz(bdVar.i());
            } else if (o16.getClass() == oh.class) {
                nqVar = new og(bdVar.i());
            } else if (o16.getClass() == ok.class) {
                nqVar = new oj(bdVar.i());
            } else if (o16.getClass() == nr.class) {
                nqVar = new nq(bdVar.i());
            }
            nh<?> nhVar = (nh) this.f30403e.put(o16.getClass(), nqVar);
            if (nhVar != null) {
                this.f30403e.put(o16.getClass(), nhVar);
                nqVar = nhVar;
            }
        }
        return (L) nqVar.b((nh<?>) o16);
    }

    @Override // com.tencent.mapsdk.internal.sj.c
    public final void b(View view, Rect rect, boolean z16) {
        Bitmap bitmapA;
        if (view == null || (bitmapA = hl.a(view)) == null) {
            return;
        }
        if (this.f30408j == null) {
            MarkerOptions markerOptionsVisible = new MarkerOptions().anchor(0.0f, 0.0f).visible(false);
            markerOptionsVisible.tag(qa.f32289c);
            markerOptionsVisible.fastLoad(true);
            Marker markerA = this.f30401c.a(markerOptionsVisible);
            this.f30408j = markerA;
            markerA.setClickable(false);
        }
        this.f30408j.setFixingPoint(rect.left, rect.top);
        this.f30408j.setIcon(BitmapDescriptorFactory.fromBitmap(this.f30399a, bitmapA));
        this.f30408j.setVisible(z16);
        kt.a(bitmapA);
    }

    private <O extends ni, L extends ng<O>> void a(int i16, O o16) {
        ng<T> ngVarA;
        nh<?> nhVar = this.f30403e.get(o16.getClass());
        if (nhVar == null || (ngVarA = nhVar.a(i16)) == 0) {
            return;
        }
        ngVarA.a((ng<T>) o16);
        nhVar.a(ngVarA);
    }

    public final <O extends ni, L extends ng<O>> L a(Class<L> cls, int i16) {
        L l16;
        nh<?> nhVar = this.f30403e.get(((ParameterizedType) cls.getGenericSuperclass()).getActualTypeArguments()[0]);
        if (nhVar == null || (l16 = (L) nhVar.a(i16)) == null) {
            return null;
        }
        return l16;
    }

    private <O extends ni, L extends ng<O>> boolean a(int i16, Class<L> cls) {
        ng ngVarA = a(cls, i16);
        if (ngVarA == null) {
            return false;
        }
        ngVarA.remove();
        return true;
    }

    @Deprecated
    private boolean a(GL10 gl10) {
        this.f30401c.f30393j.a(gl10);
        return true;
    }

    private void a(fa faVar) {
        this.f30402d = faVar;
    }

    private boolean a(float f16, float f17) {
        TappedElement tappedElementA = this.f30399a.i().a(f16, f17);
        if (tappedElementA == null || tappedElementA.type != 3) {
            return false;
        }
        fa faVar = this.f30402d;
        if (faVar == null) {
            return true;
        }
        faVar.o_();
        return true;
    }

    @Override // com.tencent.mapsdk.internal.bb
    public final void a(MotionEvent motionEvent) {
        bd bdVar = this.f30399a;
        if (bdVar == null || !this.f30406h || this.f30405g == null) {
            return;
        }
        TencentMap.OnMarkerDragListener onMarkerDragListenerT = bdVar.t();
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 2) {
                this.f30405g.setPosition(kr.a(this.f30399a.f().a(new fu((int) motionEvent.getX(), (int) motionEvent.getY()))));
                if (onMarkerDragListenerT != null) {
                    onMarkerDragListenerT.onMarkerDrag(this.f30405g);
                    return;
                }
                return;
            }
            if (action != 3 && action != 4) {
                return;
            }
        }
        this.f30406h = false;
        if (onMarkerDragListenerT != null) {
            onMarkerDragListenerT.onMarkerDragEnd(this.f30405g);
        }
        this.f30405g = null;
    }

    @Override // com.tencent.mapsdk.internal.bb
    public final void a(String str) {
        if (str.trim().length() == 0) {
            this.f30405g = null;
            this.f30406h = false;
            return;
        }
        TencentMap.OnMarkerDragListener onMarkerDragListenerT = this.f30399a.t();
        Marker marker = (Marker) this.f30401c.a(str, av.class);
        this.f30405g = marker;
        if (marker != null) {
            TencentMapContext tencentMapContext = this.f30399a;
            if (tencentMapContext instanceof bn) {
                if ((marker == null || marker != this.f30407i) ? false : go.a((bn) tencentMapContext)) {
                    return;
                }
            }
            if (!this.f30405g.isDraggable()) {
                this.f30405g = null;
                this.f30406h = false;
            } else {
                this.f30406h = true;
                if (onMarkerDragListenerT != null) {
                    onMarkerDragListenerT.onMarkerDragStart(this.f30405g);
                }
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.bb
    public final void a() {
        this.f30406h = false;
        this.f30405g = null;
    }

    private boolean a(bn bnVar, Marker marker) {
        if (marker == null || marker != this.f30407i) {
            return false;
        }
        return go.a(bnVar);
    }

    @Override // com.tencent.mapsdk.internal.sj.c
    public final void a(View view, Rect rect, boolean z16) {
        Bitmap bitmapA;
        if (view == null || rect == null || (bitmapA = hl.a(view)) == null) {
            return;
        }
        if (this.f30407i == null) {
            MarkerOptions markerOptionsVisible = new MarkerOptions().anchor(0.0f, 0.0f).visible(false);
            markerOptionsVisible.tag(qa.f32289c);
            markerOptionsVisible.fastLoad(true);
            Marker markerA = this.f30401c.a(markerOptionsVisible);
            this.f30407i = markerA;
            av avVar = (av) this.f30401c.a(markerA.getId(), av.class);
            if (avVar != null) {
                avVar.f30302b.a(new TencentMap.OnMarkerClickListener() { // from class: com.tencent.mapsdk.internal.bi.1
                    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap.OnMarkerClickListener
                    public final boolean onMarkerClick(Marker marker) {
                        bi biVar = bi.this;
                        if (biVar.f30400b == null) {
                            biVar.f30400b = kp.a(biVar.f30399a.getContext(), null, " ", 0);
                        }
                        LogUtil.a(bi.this.f30404f).a(bi.this.f30399a.getContext(), bi.this.f30400b);
                        return false;
                    }
                });
            }
        }
        this.f30407i.setFixingPoint(rect.left, rect.top);
        this.f30407i.setIcon(BitmapDescriptorFactory.fromBitmap(this.f30399a, bitmapA));
        this.f30407i.setVisible(z16);
        kt.a(bitmapA);
    }

    @Override // com.tencent.mapsdk.internal.sj.c
    public final void a(sj sjVar) {
        Marker marker = this.f30408j;
        if (marker != null) {
            marker.setVisible(false);
        }
        if (this.f30407i == null || sjVar.k()) {
            return;
        }
        this.f30407i.setVisible(false);
    }

    @Override // com.tencent.mapsdk.internal.qa.a
    public final void a(Bitmap bitmap, int i16, int i17) {
        Marker marker = this.f30409k;
        if (marker == null) {
            MarkerOptions markerOptions = new MarkerOptions();
            markerOptions.anchor(0.5f, 0.5f);
            markerOptions.tag(qa.f32289c);
            markerOptions.icon(BitmapDescriptorFactory.fromBitmap(this.f30399a, bitmap));
            Marker markerA = this.f30401c.a(markerOptions);
            this.f30409k = markerA;
            markerA.setFixingPoint(i16 / 2, i17 / 2);
            this.f30409k.setClickable(false);
        } else {
            marker.setIcon(BitmapDescriptorFactory.fromBitmap(this.f30399a, bitmap));
            this.f30409k.setFixingPoint(i16 / 2, i17 / 2);
        }
        kt.a(bitmap);
    }

    private Pair<VectorOverlay, TencentMap.IClickedObject> a(LatLng latLng, long j16, String str, String str2) {
        nh<?> nhVar = this.f30403e.get(nr.class);
        if (nhVar != null) {
            return nhVar.a(latLng, j16, str, str2);
        }
        return new Pair<>(null, null);
    }
}
