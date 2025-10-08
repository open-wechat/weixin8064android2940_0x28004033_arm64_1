package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pointers.PInt;
import java.util.LinkedList;
import java.util.List;
import wq4.i24;

/* loaded from: classes4.dex */
public final class z5 implements qa0.u {

    /* renamed from: a */
    public final /* synthetic */ b6 f161770a;

    /* renamed from: b */
    public final /* synthetic */ String f161771b;

    /* renamed from: c */
    public final /* synthetic */ LinkedList f161772c;

    /* renamed from: d */
    public final /* synthetic */ nn5.i f161773d;

    /* renamed from: e */
    public final /* synthetic */ i24 f161774e;

    /* renamed from: f */
    public final /* synthetic */ boolean f161775f;

    /* renamed from: g */
    public final /* synthetic */ List f161776g;

    /* renamed from: h */
    public final /* synthetic */ int f161777h;

    /* renamed from: i */
    public final /* synthetic */ int f161778i;

    /* renamed from: j */
    public final /* synthetic */ int f161779j;

    /* renamed from: k */
    public final /* synthetic */ PInt f161780k;

    /* renamed from: l */
    public final /* synthetic */ int f161781l;

    /* renamed from: m */
    public final /* synthetic */ List f161782m;

    public z5(b6 b6Var, String str, LinkedList linkedList, nn5.i iVar, i24 i24Var, boolean z16, List list, int i16, int i17, int i18, PInt pInt, int i19, List list2) {
        this.f161770a = b6Var;
        this.f161771b = str;
        this.f161772c = linkedList;
        this.f161773d = iVar;
        this.f161774e = i24Var;
        this.f161775f = z16;
        this.f161776g = list;
        this.f161777h = i16;
        this.f161778i = i17;
        this.f161779j = i18;
        this.f161780k = pInt;
        this.f161781l = i19;
        this.f161782m = list2;
    }

    @Override // qa0.u
    public void a(boolean z16, String str) {
        SnsMethodCalculate.markStartTimeMs("onGetThumbResult", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget$commit$1");
        if (z16) {
            b6.o(this.f161770a, str);
        }
        b6 b6Var = this.f161770a;
        String str2 = this.f161771b;
        LinkedList linkedList = this.f161772c;
        nn5.i iVar = this.f161773d;
        i24 i24Var = this.f161774e;
        boolean z17 = this.f161775f;
        List list = this.f161776g;
        int i16 = this.f161777h;
        int i17 = this.f161778i;
        int i18 = this.f161779j;
        PInt pInt = this.f161780k;
        int i19 = this.f161781l;
        List list2 = this.f161782m;
        SnsMethodCalculate.markStartTimeMs("access$doCommit", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget");
        b6Var.p(str2, linkedList, iVar, i24Var, z17, list, i16, i17, i18, pInt, i19, list2);
        SnsMethodCalculate.markEndTimeMs("access$doCommit", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget");
        SnsMethodCalculate.markEndTimeMs("onGetThumbResult", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget$commit$1");
    }
}
