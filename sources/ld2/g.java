package ld2;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f297614a;

    /* renamed from: b, reason: collision with root package name */
    public final u2 f297615b;

    /* renamed from: c, reason: collision with root package name */
    public final u2 f297616c;

    /* renamed from: d, reason: collision with root package name */
    public final u2 f297617d;

    /* renamed from: e, reason: collision with root package name */
    public final u2 f297618e;

    /* renamed from: f, reason: collision with root package name */
    public final u2 f297619f;

    /* renamed from: g, reason: collision with root package name */
    public final u2 f297620g;

    /* renamed from: h, reason: collision with root package name */
    public final u2 f297621h;

    /* renamed from: i, reason: collision with root package name */
    public final u2 f297622i;

    /* renamed from: j, reason: collision with root package name */
    public final u2 f297623j;

    /* renamed from: k, reason: collision with root package name */
    public final u2 f297624k;

    /* renamed from: l, reason: collision with root package name */
    public final u2 f297625l;

    /* renamed from: m, reason: collision with root package name */
    public final u2 f297626m;

    /* renamed from: n, reason: collision with root package name */
    public final u2 f297627n;

    public g() {
        ArrayList arrayList = new ArrayList();
        this.f297614a = arrayList;
        h hVar = new h("AppCpu", 0, 0, 6, null);
        a aVar = new a("AverageAppCpu", 0L, 0, 0L, 14, null);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new h("GoodCpu", 20, 0, 4, null));
        arrayList2.add(new h("NormalCpu", 60, 0, 4, null));
        arrayList2.add(new h("BadCpu", 100, 0, 4, null));
        u2 u2Var = new u2(hVar, aVar, arrayList2);
        this.f297615b = u2Var;
        h hVar2 = new h("VideoBitrate", 0, 0, 6, null);
        a aVar2 = new a("AverageVideoBitrate", 0L, 0, 0L, 14, null);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(new h("BadVideoBitrate", 300, 0, 4, null));
        arrayList3.add(new h("NormalVideoBitrate", 1800, 0, 4, null));
        arrayList3.add(new h("GoodVideoBitrate", Integer.MAX_VALUE, 0, 4, null));
        u2 u2Var2 = new u2(hVar2, aVar2, arrayList3);
        this.f297616c = u2Var2;
        h hVar3 = new h("AudioBitrate", 0, 0, 6, null);
        a aVar3 = new a("AverageAudioBitrate", 0L, 0, 0L, 14, null);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(new h("BadAudioBitrate", 10, 0, 4, null));
        arrayList4.add(new h("NormalAudioBitrate", 30, 0, 4, null));
        arrayList4.add(new h("GoodAudioBitrate", Integer.MAX_VALUE, 0, 4, null));
        u2 u2Var3 = new u2(hVar3, aVar3, arrayList4);
        this.f297617d = u2Var3;
        h hVar4 = new h("FrameRate", 0, 0, 6, null);
        a aVar4 = new a("AverageFrameRate", 0L, 0, 0L, 14, null);
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(new h("BadFrameRate", 5, 0, 4, null));
        arrayList5.add(new h("NormalFrameRate", 12, 0, 4, null));
        arrayList5.add(new h("GoodFrameRate", Integer.MAX_VALUE, 0, 4, null));
        u2 u2Var4 = new u2(hVar4, aVar4, arrayList5);
        this.f297618e = u2Var4;
        this.f297619f = new u2(new h("Width", 0, 0, 6, null), null, null);
        this.f297620g = new u2(new h("Height", 0, 0, 6, null), null, null);
        this.f297621h = new u2(new h("GOP", 0, 0, 6, null), null, null);
        h hVar5 = new h("NetSpeed", 0, 0, 6, null);
        a aVar5 = new a("AverageNetSpeed", 0L, 0, 0L, 14, null);
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(new h("BadNetSpeed", 300, 0, 4, null));
        arrayList6.add(new h("NormalNetSpeed", 1800, 0, 4, null));
        arrayList6.add(new h("GoodNetSpeed", Integer.MAX_VALUE, 0, 4, null));
        u2 u2Var5 = new u2(hVar5, aVar5, arrayList6);
        this.f297622i = u2Var5;
        h hVar6 = new h("NetJit", 0, 0, 6, null);
        a aVar6 = new a("AverageNetJit", 0L, 0, 0L, 14, null);
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(new h("GoodNetJit", 3, 0, 4, null));
        arrayList7.add(new h("NormalNetJit", 10, 0, 4, null));
        arrayList7.add(new h("BadNetJit", Integer.MAX_VALUE, 0, 4, null));
        u2 u2Var6 = new u2(hVar6, aVar6, arrayList7);
        this.f297623j = u2Var6;
        h hVar7 = new h("AVRecInterval", 0, 0, 6, null);
        a aVar7 = new a("AverageAVRecInterval", 0L, 0, 0L, 14, null);
        ArrayList arrayList8 = new ArrayList();
        arrayList8.add(new h("GoodAVRecInterval", 10, 0, 4, null));
        arrayList8.add(new h("NormalAVRecInterval", 50, 0, 4, null));
        arrayList8.add(new h("BadAVRecInterval", Integer.MAX_VALUE, 0, 4, null));
        u2 u2Var7 = new u2(hVar7, aVar7, arrayList8);
        this.f297624k = u2Var7;
        h hVar8 = new h("AVPlayInterval", 0, 0, 6, null);
        a aVar8 = new a("AverageAVPlayInterval", 0L, 0, 0L, 14, null);
        ArrayList arrayList9 = new ArrayList();
        arrayList9.add(new h("GoodAVPlayInterval", 10, 0, 4, null));
        arrayList9.add(new h("NormalAVPlayInterval", 50, 0, 4, null));
        arrayList9.add(new h("BadAVPlayInterval", Integer.MAX_VALUE, 0, 4, null));
        u2 u2Var8 = new u2(hVar8, aVar8, arrayList9);
        this.f297625l = u2Var8;
        h hVar9 = new h(" VideoCache", 0, 0, 6, null);
        a aVar9 = new a("AverageVideoCache", 0L, 0, 0L, 14, null);
        ArrayList arrayList10 = new ArrayList();
        arrayList10.add(new h("BadVideoCache", 100, 0, 4, null));
        arrayList10.add(new h("NormalVideoCache", 1500, 0, 4, null));
        arrayList10.add(new h("GoodVideoCache", Integer.MAX_VALUE, 0, 4, null));
        u2 u2Var9 = new u2(hVar9, aVar9, arrayList10);
        this.f297626m = u2Var9;
        h hVar10 = new h(" SumCacheSize", 0, 0, 6, null);
        a aVar10 = new a("AverageSumCacheSize", 0L, 0, 0L, 14, null);
        ArrayList arrayList11 = new ArrayList();
        arrayList11.add(new h("BadSumCacheSize", 100, 0, 4, null));
        arrayList11.add(new h("NormalSumCacheSize", 1500, 0, 4, null));
        arrayList11.add(new h("GoodSumCacheSize", Integer.MAX_VALUE, 0, 4, null));
        u2 u2Var10 = new u2(hVar10, aVar10, arrayList11);
        this.f297627n = u2Var10;
        arrayList.add(u2Var);
        arrayList.add(u2Var2);
        arrayList.add(u2Var3);
        arrayList.add(u2Var4);
        arrayList.add(u2Var5);
        arrayList.add(u2Var6);
        arrayList.add(u2Var7);
        arrayList.add(u2Var8);
        arrayList.add(u2Var9);
        arrayList.add(u2Var10);
    }
}
