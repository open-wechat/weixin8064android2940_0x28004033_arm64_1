package com.tencent.mm.plugin.sns.ad.improve.base.item;

import android.content.Context;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;
import vr3.p;
import vr3.r;
import vr3.s;
import wr3.l;

/* loaded from: classes4.dex */
public abstract class a extends FrameLayout {

    /* renamed from: d */
    public final Context f152978d;

    /* renamed from: e */
    public l f152979e;

    /* renamed from: f */
    public l f152980f;

    /* renamed from: g */
    public l f152981g;

    /* renamed from: h */
    public l f152982h;

    /* renamed from: i */
    public l f152983i;

    /* renamed from: m */
    public l f152984m;

    /* renamed from: n */
    public l f152985n;

    /* renamed from: o */
    public l f152986o;

    /* renamed from: p */
    public l f152987p;

    /* renamed from: q */
    public final xr3.c f152988q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context mContext) {
        super(mContext);
        o.g(mContext, "mContext");
        this.f152978d = mContext;
        this.f152988q = new xr3.c("AdItem");
    }

    public abstract String a();

    /* JADX WARN: Can't wrap try/catch for region: R(14:729|(1:731)(1:732)|(1:734)(1:735)|(4:737|(22:739|(1:741)(1:742)|743|(1:745)(1:746)|747|(1:749)(1:750)|751|(1:753)(1:754)|755|(1:757)(1:758)|759|(1:761)(1:762)|763|(1:765)(1:766)|(1:768)|769|967|770|(1:772)(1:773)|(1:775)(1:776)|(3:(1:779)|780|(1:(1:783))(1:(1:785)))(1:789)|(1:791))(1:792)|793|(11:795|796|806|(1:808)(5:809|(2:811|(1:813))(1:814)|815|(1:817)|818)|819|(9:821|(1:823)(1:824)|(1:827)|828|(1:830)(1:831)|(1:834)|835|(1:838)|839)(9:841|(1:844)|845|(1:847)|848|(1:850)(1:851)|(1:854)|855|(6:857|(1:861)(1:860)|862|(1:894)(6:867|(2:871|(1:873))|(1:(1:887))(2:877|(1:881))|(1:889)|(1:892)|893)|895|(1:897)(9:898|(1:900)(1:901)|902|(1:904)(1:905)|906|907|966|908|(6:910|(1:912)(1:913)|(3:915|(1:917)(1:918)|(1:920))|921|(4:923|(12:925|(1:927)(1:928)|929|(1:931)(1:932)|933|(1:935)(1:936)|937|(1:939)(1:940)|941|(1:943)(1:944)|(1:946)(1:947)|948)|949|(1:951))(2:952|(1:954))|958)(0)))(0))|840|907|966|908|(0)(0))(1:797))(4:798|(1:800)|801|(1:803))|804|806|(0)(0)|819|(0)(0)|840|907|966|908|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:956:0x0bf3, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:957:0x0bf4, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e(r33, "refreshCommonShakeView, exp=" + r0, null);
        pw3.p.c("refreshCommonShakeView, adImproveVideoItem", r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:666:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:667:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:670:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:671:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:674:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:675:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:678:0x05e3  */
    /* JADX WARN: Removed duplicated region for block: B:696:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:698:0x0628  */
    /* JADX WARN: Removed duplicated region for block: B:700:0x0635  */
    /* JADX WARN: Removed duplicated region for block: B:705:0x0662  */
    /* JADX WARN: Removed duplicated region for block: B:716:0x0687  */
    /* JADX WARN: Removed duplicated region for block: B:805:0x0900  */
    /* JADX WARN: Removed duplicated region for block: B:808:0x091c  */
    /* JADX WARN: Removed duplicated region for block: B:809:0x0922  */
    /* JADX WARN: Removed duplicated region for block: B:821:0x095d  */
    /* JADX WARN: Removed duplicated region for block: B:841:0x09ae  */
    /* JADX WARN: Removed duplicated region for block: B:861:0x0a31  */
    /* JADX WARN: Removed duplicated region for block: B:910:0x0b70 A[Catch: Exception -> 0x0bf3, TryCatch #1 {Exception -> 0x0bf3, blocks: (B:908:0x0b6c, B:910:0x0b70, B:915:0x0b83, B:917:0x0b89, B:921:0x0b90, B:923:0x0b95, B:925:0x0b99, B:927:0x0b9d, B:929:0x0ba3, B:931:0x0ba7, B:933:0x0bad, B:935:0x0bb1, B:937:0x0bb5, B:939:0x0bbb, B:941:0x0bc1, B:943:0x0bc5, B:946:0x0bcb, B:948:0x0bd9, B:949:0x0bdc, B:951:0x0be0, B:952:0x0bea, B:954:0x0bee), top: B:966:0x0b6c }] */
    /* JADX WARN: Removed duplicated region for block: B:952:0x0bea A[Catch: Exception -> 0x0bf3, TryCatch #1 {Exception -> 0x0bf3, blocks: (B:908:0x0b6c, B:910:0x0b70, B:915:0x0b83, B:917:0x0b89, B:921:0x0b90, B:923:0x0b95, B:925:0x0b99, B:927:0x0b9d, B:929:0x0ba3, B:931:0x0ba7, B:933:0x0bad, B:935:0x0bb1, B:937:0x0bb5, B:939:0x0bbb, B:941:0x0bc1, B:943:0x0bc5, B:946:0x0bcb, B:948:0x0bd9, B:949:0x0bdc, B:951:0x0be0, B:952:0x0bea, B:954:0x0bee), top: B:966:0x0b6c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(boolean r40) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 3195
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.improve.base.item.a.b(boolean):void");
    }

    public abstract p getBaseActionProvider();

    public abstract r getBaseDataProvider();

    public abstract s getBaseLayoutProvider();

    public final l getMAdTagElement() {
        SnsMethodCalculate.markStartTimeMs("getMAdTagElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        l lVar = this.f152981g;
        SnsMethodCalculate.markEndTimeMs("getMAdTagElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        return lVar;
    }

    public final l getMAddressElement() {
        SnsMethodCalculate.markStartTimeMs("getMAddressElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        l lVar = this.f152984m;
        SnsMethodCalculate.markEndTimeMs("getMAddressElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        return lVar;
    }

    public final l getMAvatarElement() {
        SnsMethodCalculate.markStartTimeMs("getMAvatarElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        l lVar = this.f152979e;
        SnsMethodCalculate.markEndTimeMs("getMAvatarElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        return lVar;
    }

    public final l getMChainElement() {
        SnsMethodCalculate.markStartTimeMs("getMChainElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        l lVar = this.f152987p;
        SnsMethodCalculate.markEndTimeMs("getMChainElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        return lVar;
    }

    public final l getMCommentElement() {
        SnsMethodCalculate.markStartTimeMs("getMCommentElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        l lVar = this.f152985n;
        SnsMethodCalculate.markEndTimeMs("getMCommentElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        return lVar;
    }

    public final l getMContentTextElement() {
        SnsMethodCalculate.markStartTimeMs("getMContentTextElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        l lVar = this.f152982h;
        SnsMethodCalculate.markEndTimeMs("getMContentTextElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        return lVar;
    }

    public final Context getMContext() {
        SnsMethodCalculate.markStartTimeMs("getMContext", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        SnsMethodCalculate.markEndTimeMs("getMContext", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        return this.f152978d;
    }

    public final l getMLinkElement() {
        SnsMethodCalculate.markStartTimeMs("getMLinkElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        l lVar = this.f152983i;
        SnsMethodCalculate.markEndTimeMs("getMLinkElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        return lVar;
    }

    public final l getMNickNameElement() {
        SnsMethodCalculate.markStartTimeMs("getMNickNameElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        l lVar = this.f152980f;
        SnsMethodCalculate.markEndTimeMs("getMNickNameElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        return lVar;
    }

    public final l getMTimeElement() {
        SnsMethodCalculate.markStartTimeMs("getMTimeElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        l lVar = this.f152986o;
        SnsMethodCalculate.markEndTimeMs("getMTimeElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        return lVar;
    }

    public final void setMAdTagElement(l lVar) {
        SnsMethodCalculate.markStartTimeMs("setMAdTagElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        this.f152981g = lVar;
        SnsMethodCalculate.markEndTimeMs("setMAdTagElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
    }

    public final void setMAddressElement(l lVar) {
        SnsMethodCalculate.markStartTimeMs("setMAddressElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        this.f152984m = lVar;
        SnsMethodCalculate.markEndTimeMs("setMAddressElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
    }

    public final void setMAvatarElement(l lVar) {
        SnsMethodCalculate.markStartTimeMs("setMAvatarElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        this.f152979e = lVar;
        SnsMethodCalculate.markEndTimeMs("setMAvatarElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
    }

    public final void setMChainElement(l lVar) {
        SnsMethodCalculate.markStartTimeMs("setMChainElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        this.f152987p = lVar;
        SnsMethodCalculate.markEndTimeMs("setMChainElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
    }

    public final void setMCommentElement(l lVar) {
        SnsMethodCalculate.markStartTimeMs("setMCommentElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        this.f152985n = lVar;
        SnsMethodCalculate.markEndTimeMs("setMCommentElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
    }

    public final void setMContentTextElement(l lVar) {
        SnsMethodCalculate.markStartTimeMs("setMContentTextElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        this.f152982h = lVar;
        SnsMethodCalculate.markEndTimeMs("setMContentTextElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
    }

    public final void setMLinkElement(l lVar) {
        SnsMethodCalculate.markStartTimeMs("setMLinkElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        this.f152983i = lVar;
        SnsMethodCalculate.markEndTimeMs("setMLinkElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
    }

    public final void setMNickNameElement(l lVar) {
        SnsMethodCalculate.markStartTimeMs("setMNickNameElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        this.f152980f = lVar;
        SnsMethodCalculate.markEndTimeMs("setMNickNameElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
    }

    public final void setMTimeElement(l lVar) {
        SnsMethodCalculate.markStartTimeMs("setMTimeElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        this.f152986o = lVar;
        SnsMethodCalculate.markEndTimeMs("setMTimeElement", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
    }
}
