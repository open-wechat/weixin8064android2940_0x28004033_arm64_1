package com.tencent.mm.plugin.finder.highlight;

import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.LinkedList;
import oh5.f0;
import ph5.d0;
import wq4.v51;
import wq4.w51;
import y42.l0;

/* loaded from: classes9.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f105623d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f105624e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l0 f105625f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(s sVar, s0 s0Var, l0 l0Var) {
        super(0);
        this.f105623d = sVar;
        this.f105624e = s0Var;
        this.f105625f = l0Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.protobuf.g necessary_params_bytes;
        com.tencent.mm.protobuf.g necessary_params_bytes2;
        FinderVideoLayout finderVideoLayout;
        s sVar = this.f105623d;
        s0 s0Var = this.f105624e;
        sVar.f105628d = s0Var;
        if (s0Var != null && (finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k)) != null) {
            q qVar = new q(sVar);
            sVar.f105632h = qVar;
            finderVideoLayout.s(qVar);
        }
        r rVar = new r(sVar);
        n nVar = sVar.f105630f;
        nVar.f105615b = rVar;
        m2.j("Finder.FinderLiveHighlightDrawerUIC", "add highlight progress listener to drawer", null);
        l0 l0Var = this.f105625f;
        NativeInfo native_info = l0Var.f429607a.getNative_info();
        if (native_info != null && native_info.getNative_type() == 56) {
            FinderJumpInfo finderJumpInfo = l0Var.f429607a;
            NativeInfo native_info2 = finderJumpInfo.getNative_info();
            if (((native_info2 == null || (necessary_params_bytes2 = native_info2.getNecessary_params_bytes()) == null) ? 0 : necessary_params_bytes2.f181696a.length) > 0) {
                w51 w51Var = new w51();
                NativeInfo native_info3 = finderJumpInfo.getNative_info();
                byte[] bArrG = (native_info3 == null || (necessary_params_bytes = native_info3.getNecessary_params_bytes()) == null) ? null : necessary_params_bytes.g();
                if (bArrG != null) {
                    try {
                        w51Var.parseFrom(bArrG);
                    } catch (Exception e16) {
                        m2.m("safeParser", "", e16);
                    }
                }
                nVar.getClass();
                LinkedList<v51> list = w51Var.getList(0);
                kotlin.jvm.internal.o.f(list, "getInfo_list(...)");
                ArrayList arrayList = new ArrayList(d0.q(list, 10));
                for (v51 v51Var : list) {
                    kotlin.jvm.internal.o.d(v51Var);
                    arrayList.add(new d(v51Var));
                }
                ArrayList arrayList2 = nVar.f105616c;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                WxRecyclerAdapter wxRecyclerAdapter = nVar.f105618e;
                if (wxRecyclerAdapter == null) {
                    kotlin.jvm.internal.o.o("adapter");
                    throw null;
                }
                wxRecyclerAdapter.notifyDataSetChanged();
                FinderLiveHighlightDrawer finderLiveHighlightDrawer = sVar.f105629e;
                if (finderLiveHighlightDrawer != null) {
                    if (s0Var != null) {
                        s0Var.getAdapterPosition();
                    }
                    finderLiveHighlightDrawer.r(true, true, 0);
                }
            }
        }
        return f0.f319900a;
    }
}
