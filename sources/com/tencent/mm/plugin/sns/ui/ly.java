package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pointers.PInt;
import java.util.LinkedList;
import java.util.List;
import wq4.i24;

/* loaded from: classes4.dex */
public class ly implements qa0.u {

    /* renamed from: a */
    public final /* synthetic */ int f159883a;

    /* renamed from: b */
    public final /* synthetic */ nn5.i f159884b;

    /* renamed from: c */
    public final /* synthetic */ String f159885c;

    /* renamed from: d */
    public final /* synthetic */ List f159886d;

    /* renamed from: e */
    public final /* synthetic */ i24 f159887e;

    /* renamed from: f */
    public final /* synthetic */ LinkedList f159888f;

    /* renamed from: g */
    public final /* synthetic */ int f159889g;

    /* renamed from: h */
    public final /* synthetic */ boolean f159890h;

    /* renamed from: i */
    public final /* synthetic */ List f159891i;

    /* renamed from: j */
    public final /* synthetic */ PInt f159892j;

    /* renamed from: k */
    public final /* synthetic */ int f159893k;

    /* renamed from: l */
    public final /* synthetic */ int f159894l;

    /* renamed from: m */
    public final /* synthetic */ my f159895m;

    public ly(my myVar, int i16, nn5.i iVar, String str, List list, i24 i24Var, LinkedList linkedList, int i17, boolean z16, List list2, PInt pInt, int i18, int i19) {
        this.f159895m = myVar;
        this.f159883a = i16;
        this.f159884b = iVar;
        this.f159885c = str;
        this.f159886d = list;
        this.f159887e = i24Var;
        this.f159888f = linkedList;
        this.f159889g = i17;
        this.f159890h = z16;
        this.f159891i = list2;
        this.f159892j = pInt;
        this.f159893k = i18;
        this.f159894l = i19;
    }

    @Override // qa0.u
    public void a(boolean z16, String str) {
        SnsMethodCalculate.markStartTimeMs("onGetThumbResult", "com.tencent.mm.plugin.sns.ui.TingMusicWidget$3");
        if (z16) {
            my.o(this.f159895m, str);
        }
        my myVar = this.f159895m;
        int i16 = this.f159883a;
        nn5.i iVar = this.f159884b;
        String str2 = this.f159885c;
        List list = this.f159886d;
        i24 i24Var = this.f159887e;
        LinkedList linkedList = this.f159888f;
        int i17 = this.f159889g;
        boolean z17 = this.f159890h;
        List list2 = this.f159891i;
        PInt pInt = this.f159892j;
        int i18 = this.f159893k;
        int i19 = this.f159894l;
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
        myVar.p(i16, iVar, str2, list, i24Var, linkedList, i17, z17, list2, pInt, i18, i19);
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
        com.tencent.mm.plugin.sns.model.l4.Vc().d();
        SnsMethodCalculate.markEndTimeMs("onGetThumbResult", "com.tencent.mm.plugin.sns.ui.TingMusicWidget$3");
    }
}
