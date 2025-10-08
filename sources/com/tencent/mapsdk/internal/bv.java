package com.tencent.mapsdk.internal;

import android.graphics.Bitmap;
import com.tencent.map.sdk.utilities.heatmap.Gradient;
import com.tencent.map.sdk.utilities.heatmap.HeatMapTileProvider;
import com.tencent.map.sdk.utilities.visualization.datamodels.WeightedLatLng;
import com.tencent.mapsdk.internal.ko;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.Tile;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public final class bv extends HeatMapTileProvider {

    /* renamed from: a, reason: collision with root package name */
    static final double f30466a = 1.0d;

    /* renamed from: b, reason: collision with root package name */
    private static final boolean f30467b = false;

    /* renamed from: c, reason: collision with root package name */
    private static final int f30468c = 256;

    /* renamed from: d, reason: collision with root package name */
    private static final int f30469d = 1280;

    /* renamed from: e, reason: collision with root package name */
    private static final int f30470e = 5;

    /* renamed from: f, reason: collision with root package name */
    private static final int f30471f = 11;

    /* renamed from: g, reason: collision with root package name */
    private static final int f30472g = 22;

    /* renamed from: h, reason: collision with root package name */
    private final HeatMapTileProvider.OnHeatMapReadyListener f30473h;

    /* renamed from: i, reason: collision with root package name */
    private HeatMapTileProvider.HeatTileGenerator f30474i;

    /* renamed from: j, reason: collision with root package name */
    private gd<bw> f30475j;

    /* renamed from: k, reason: collision with root package name */
    private Collection<bw> f30476k;

    /* renamed from: l, reason: collision with root package name */
    private ft f30477l;

    /* renamed from: m, reason: collision with root package name */
    private int f30478m;

    /* renamed from: n, reason: collision with root package name */
    private Gradient f30479n;

    /* renamed from: o, reason: collision with root package name */
    private int[] f30480o;

    /* renamed from: p, reason: collision with root package name */
    private double[] f30481p;

    /* renamed from: q, reason: collision with root package name */
    private double f30482q;

    /* renamed from: r, reason: collision with root package name */
    private double[] f30483r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f30484s;

    /* renamed from: com.tencent.mapsdk.internal.bv$1, reason: invalid class name */
    public class AnonymousClass1 extends ko.g<Boolean> {
        public AnonymousClass1() {
        }

        private Boolean a() {
            if (bv.this.f30484s) {
                return Boolean.FALSE;
            }
            if (bv.this.f30474i != null) {
                bv bvVar = bv.this;
                bvVar.f30481p = bvVar.f30474i.generateKernel(bv.this.f30478m);
            } else {
                bv bvVar2 = bv.this;
                bvVar2.f30481p = bv.a(bvVar2.f30478m, bv.this.f30478m / 3.0d);
            }
            bv bvVar3 = bv.this;
            bvVar3.setGradient(bvVar3.f30479n);
            bv bvVar4 = bv.this;
            bvVar4.a(bvVar4.f30476k);
            bv.f(bv.this);
            if (bv.this.f30473h != null) {
                bv.this.f30473h.onHeatMapReady();
            }
            return Boolean.TRUE;
        }

        @Override // java.util.concurrent.Callable
        public final /* synthetic */ Object call() {
            if (bv.this.f30484s) {
                return Boolean.FALSE;
            }
            if (bv.this.f30474i != null) {
                bv bvVar = bv.this;
                bvVar.f30481p = bvVar.f30474i.generateKernel(bv.this.f30478m);
            } else {
                bv bvVar2 = bv.this;
                bvVar2.f30481p = bv.a(bvVar2.f30478m, bv.this.f30478m / 3.0d);
            }
            bv bvVar3 = bv.this;
            bvVar3.setGradient(bvVar3.f30479n);
            bv bvVar4 = bv.this;
            bvVar4.a(bvVar4.f30476k);
            bv.f(bv.this);
            if (bv.this.f30473h != null) {
                bv.this.f30473h.onHeatMapReady();
            }
            return Boolean.TRUE;
        }
    }

    public bv(HeatMapTileProvider.Builder builder) throws SecurityException {
        this.f30476k = d(builder.getData());
        this.f30478m = builder.getRadius();
        this.f30479n = builder.getGradient();
        this.f30482q = builder.getOpacity();
        this.f30473h = builder.getReadyListener();
        this.f30474i = builder.getHeatTileGenerator();
        if (this.f30476k != null) {
            ko.a((ko.g) new AnonymousClass1()).a((ko.b.a) Boolean.FALSE);
        }
    }

    public static /* synthetic */ boolean f(bv bvVar) {
        bvVar.f30484s = true;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00dc  */
    @Override // com.tencent.tencentmap.mapsdk.maps.model.TileProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.tencentmap.mapsdk.maps.model.Tile getTile(int r42, int r43, int r44) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.bv.getTile(int, int, int):com.tencent.tencentmap.mapsdk.maps.model.Tile");
    }

    @Override // com.tencent.map.sdk.utilities.heatmap.HeatMapTileProvider
    public final void setData(Collection<LatLng> collection) {
        ArrayList arrayList = new ArrayList();
        Iterator<LatLng> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(new bw(it.next()));
        }
        a(arrayList);
    }

    @Override // com.tencent.map.sdk.utilities.heatmap.HeatMapTileProvider
    public final void setGradient(Gradient gradient) {
        this.f30479n = gradient;
        HeatMapTileProvider.HeatTileGenerator heatTileGenerator = this.f30474i;
        if (heatTileGenerator != null) {
            this.f30480o = heatTileGenerator.generateColorMap(this.f30482q);
        } else {
            this.f30480o = gradient.generateColorMap(this.f30482q);
        }
    }

    @Override // com.tencent.map.sdk.utilities.heatmap.HeatMapTileProvider
    public final void setHeatTileGenerator(HeatMapTileProvider.HeatTileGenerator heatTileGenerator) {
        this.f30474i = heatTileGenerator;
        if (heatTileGenerator != null) {
            this.f30481p = heatTileGenerator.generateKernel(this.f30478m);
            this.f30480o = this.f30474i.generateColorMap(this.f30482q);
        }
    }

    @Override // com.tencent.map.sdk.utilities.heatmap.HeatMapTileProvider
    public final void setOpacity(double d16) {
        this.f30482q = d16;
        setGradient(this.f30479n);
    }

    @Override // com.tencent.map.sdk.utilities.heatmap.HeatMapTileProvider
    public final void setRadius(int i16) {
        if (i16 <= 0) {
            return;
        }
        this.f30478m = i16;
        HeatMapTileProvider.HeatTileGenerator heatTileGenerator = this.f30474i;
        if (heatTileGenerator != null) {
            this.f30481p = heatTileGenerator.generateKernel(i16);
        } else {
            this.f30481p = a(i16, i16 / 3.0d);
        }
        this.f30483r = a(this.f30478m);
    }

    @Override // com.tencent.map.sdk.utilities.heatmap.HeatMapTileProvider
    public final <T extends WeightedLatLng> void setWeightedData(Collection<T> collection) {
        a(d(collection));
    }

    private static ft b(Collection<bw> collection) {
        Iterator<bw> it = collection.iterator();
        fu fuVar = it.next().f30488b;
        double d16 = fuVar.f30905a;
        double d17 = d16;
        double d18 = fuVar.f30906b;
        double d19 = d18;
        while (it.hasNext()) {
            fu fuVar2 = it.next().f30488b;
            double d26 = fuVar2.f30905a;
            double d27 = fuVar2.f30906b;
            if (d26 < d16) {
                d16 = d26;
            }
            if (d26 > d17) {
                d17 = d26;
            }
            if (d27 < d18) {
                d18 = d27;
            }
            if (d27 > d19) {
                d19 = d27;
            }
        }
        return new ft(d16, d17, d18, d19);
    }

    private static Collection<bw> c(Collection<LatLng> collection) {
        ArrayList arrayList = new ArrayList();
        Iterator<LatLng> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(new bw(it.next()));
        }
        return arrayList;
    }

    private static <T extends WeightedLatLng> Collection<bw> d(Collection<T> collection) {
        ArrayList arrayList = new ArrayList();
        for (T t16 : collection) {
            arrayList.add(new bw(t16.getPoint(), t16.getIntensity()));
        }
        return arrayList;
    }

    private void a() throws SecurityException {
        if (this.f30476k != null) {
            ko.a((ko.g) new AnonymousClass1()).a((ko.b.a) Boolean.FALSE);
        }
    }

    public final void a(Collection<bw> collection) {
        this.f30476k = collection;
        if (!collection.isEmpty()) {
            ft ftVarB = b(this.f30476k);
            this.f30477l = ftVarB;
            this.f30475j = new gd<>(ftVarB);
            Iterator<bw> it = this.f30476k.iterator();
            while (it.hasNext()) {
                this.f30475j.a((gd<bw>) it.next());
            }
            this.f30483r = a(this.f30478m);
            return;
        }
        throw new IllegalArgumentException("No input points.");
    }

    private double[] a(int i16) {
        int i17;
        double[] dArr = new double[22];
        int i18 = 5;
        while (true) {
            if (i18 >= 11) {
                break;
            }
            dArr[i18] = a(this.f30476k, this.f30477l, i16, (int) (Math.pow(2.0d, i18 - 3) * 1280.0d));
            if (i18 == 5) {
                for (int i19 = 0; i19 < i18; i19++) {
                    dArr[i19] = dArr[i18];
                }
            }
            i18++;
        }
        for (i17 = 11; i17 < 22; i17++) {
            dArr[i17] = dArr[10];
        }
        return dArr;
    }

    private static Tile a(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        return new Tile(256, 256, byteArrayOutputStream.toByteArray());
    }

    public static double[] a(int i16, double d16) {
        double[] dArr = new double[(i16 * 2) + 1];
        for (int i17 = -i16; i17 <= i16; i17++) {
            dArr[i17 + i16] = Math.exp(((-i17) * i17) / ((2.0d * d16) * d16));
        }
        return dArr;
    }

    private static double[][] a(double[][] dArr, double[] dArr2) {
        int iFloor = (int) Math.floor(dArr2.length / 2.0d);
        int length = dArr.length;
        int i16 = length - (iFloor * 2);
        int i17 = (iFloor + i16) - 1;
        double[][] dArr3 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, length);
        for (int i18 = 0; i18 < length; i18++) {
            for (int i19 = 0; i19 < length; i19++) {
                double d16 = dArr[i18][i19];
                if (d16 != 0.0d) {
                    int i26 = i18 + iFloor;
                    if (i17 < i26) {
                        i26 = i17;
                    }
                    int i27 = i26 + 1;
                    int i28 = i18 - iFloor;
                    for (int i29 = iFloor > i28 ? iFloor : i28; i29 < i27; i29++) {
                        double[] dArr4 = dArr3[i29];
                        dArr4[i19] = dArr4[i19] + (dArr2[i29 - i28] * d16);
                    }
                }
            }
        }
        double[][] dArr5 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i16, i16);
        for (int i36 = iFloor; i36 < i17 + 1; i36++) {
            for (int i37 = 0; i37 < length; i37++) {
                double d17 = dArr3[i36][i37];
                if (d17 != 0.0d) {
                    int i38 = i37 + iFloor;
                    if (i17 < i38) {
                        i38 = i17;
                    }
                    int i39 = i38 + 1;
                    int i46 = i37 - iFloor;
                    for (int i47 = iFloor > i46 ? iFloor : i46; i47 < i39; i47++) {
                        double[] dArr6 = dArr5[i36 - iFloor];
                        int i48 = i47 - iFloor;
                        dArr6[i48] = dArr6[i48] + (dArr2[i47 - i46] * d17);
                    }
                }
            }
        }
        return dArr5;
    }

    private static Bitmap a(double[][] dArr, int[] iArr, double d16) {
        int i16 = iArr[iArr.length - 1];
        double length = (iArr.length - 1) / d16;
        int length2 = dArr.length;
        int[] iArr2 = new int[length2 * length2];
        for (int i17 = 0; i17 < length2; i17++) {
            for (int i18 = 0; i18 < length2; i18++) {
                double d17 = dArr[i18][i17];
                int i19 = (i17 * length2) + i18;
                int i26 = (int) (d17 * length);
                if (d17 != 0.0d) {
                    if (i26 < iArr.length) {
                        iArr2[i19] = iArr[i26];
                    } else {
                        iArr2[i19] = i16;
                    }
                } else {
                    iArr2[i19] = 0;
                }
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(length2, length2, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.setPixels(iArr2, 0, length2, 0, 0, length2, length2);
        return bitmapCreateBitmap;
    }

    private static double a(Collection<bw> collection, ft ftVar, int i16, int i17) {
        double d16 = ftVar.f30899a;
        double d17 = ftVar.f30901c;
        double d18 = ftVar.f30900b;
        double d19 = d17 - d16;
        double d26 = ftVar.f30902d - d18;
        if (d19 <= d26) {
            d19 = d26;
        }
        double d27 = ((int) ((i17 / (i16 * 2)) + 0.5d)) / d19;
        HashMap map = new HashMap();
        double dDoubleValue = 0.0d;
        for (bw bwVar : collection) {
            fu fuVar = bwVar.f30488b;
            double d28 = fuVar.f30905a;
            double d29 = fuVar.f30906b;
            int i18 = (int) ((d28 - d16) * d27);
            int i19 = (int) ((d29 - d18) * d27);
            Map map2 = (Map) map.get(Integer.valueOf(i18));
            if (map2 == null) {
                map2 = new HashMap();
                map.put(Integer.valueOf(i18), map2);
            }
            Double dValueOf = (Double) map2.get(Integer.valueOf(i19));
            if (dValueOf == null) {
                dValueOf = Double.valueOf(0.0d);
            }
            Double dValueOf2 = Double.valueOf(dValueOf.doubleValue() + bwVar.f30489c);
            map2.put(Integer.valueOf(i19), dValueOf2);
            if (dValueOf2.doubleValue() > dDoubleValue) {
                dDoubleValue = dValueOf2.doubleValue();
            }
        }
        return dDoubleValue;
    }
}
