package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.FinderEmojiView;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class w9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderCommentInfo f128171d;

    /* renamed from: e */
    public final /* synthetic */ ca f128172e;

    /* renamed from: f */
    public final /* synthetic */ View f128173f;

    /* renamed from: g */
    public final /* synthetic */ c75.s0 f128174g;

    /* renamed from: h */
    public final /* synthetic */ BaseFinderFeed f128175h;

    public w9(FinderCommentInfo finderCommentInfo, ca caVar, View view, c75.s0 s0Var, BaseFinderFeed baseFinderFeed) {
        this.f128171d = finderCommentInfo;
        this.f128172e = caVar;
        this.f128173f = view;
        this.f128174g = s0Var;
        this.f128175h = baseFinderFeed;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        IEmojiInfo emojiInfo;
        String strConcat;
        LinkedList list;
        wq4.e30 e30Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderDescCommentContentUIC$show$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderCommentInfo finderCommentInfo = this.f128171d;
        if (finderCommentInfo.getContent_type() == 2) {
            wq4.z20 content_info = finderCommentInfo.getContent_info();
            if (content_info == null || (list = content_info.getList(1)) == null || (e30Var = (wq4.e30) ph5.n0.X(list)) == null) {
                strConcat = null;
            } else {
                String string = e30Var.getString(7);
                if (string == null || string.length() == 0) {
                    String string2 = e30Var.getString(0);
                    if (string2 == null) {
                        string2 = "";
                    }
                    String string3 = e30Var.getString(1);
                    strConcat = string2.concat(string3 != null ? string3 : "");
                } else {
                    String string4 = e30Var.getString(7);
                    if (string4 == null) {
                        string4 = "";
                    }
                    String string5 = e30Var.getString(8);
                    strConcat = string4.concat(string5 != null ? string5 : "");
                }
            }
            ca caVar = this.f128172e;
            long j16 = caVar.f125963g;
            FinderCommentInfo finderCommentInfo2 = caVar.f125965i;
            caVar.T3("image_popular_comment", "view_clk", j16, finderCommentInfo2 != null ? finderCommentInfo2.getCommentId() : 0L, ph5.c1.k(new oh5.l("media_url", strConcat)));
        } else if (finderCommentInfo.getContent_type() == 1) {
            ca caVar2 = this.f128172e;
            long j17 = caVar2.f125963g;
            FinderCommentInfo finderCommentInfo3 = caVar2.f125965i;
            long commentId = finderCommentInfo3 != null ? finderCommentInfo3.getCommentId() : 0L;
            oh5.l[] lVarArr = new oh5.l[1];
            FinderEmojiView finderEmojiView = (FinderEmojiView) this.f128173f.findViewById(R.id.det);
            String md52 = (finderEmojiView == null || (emojiInfo = finderEmojiView.getEmojiInfo()) == null) ? null : emojiInfo.getMd5();
            lVarArr[0] = new oh5.l("emoticon_md5", md52 != null ? md52 : "");
            caVar2.T3("play_finish_big_sticker_bubble", "view_clk", j17, commentId, ph5.c1.k(lVarArr));
        }
        BaseFinderFeed baseFinderFeed = this.f128175h;
        ca caVar3 = this.f128172e;
        FinderCommentInfo finderCommentInfo4 = caVar3.f125965i;
        long commentId2 = finderCommentInfo4 != null ? finderCommentInfo4.getCommentId() : 0L;
        c75.s0 s0Var = this.f128174g;
        androidx.recyclerview.widget.c2 c2Var = s0Var.f20432f;
        WxRecyclerAdapter wxRecyclerAdapter = c2Var instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) c2Var : null;
        c75.r rVarS0 = wxRecyclerAdapter != null ? wxRecyclerAdapter.s0(s0Var.getItemViewType()) : null;
        com.tencent.mm.plugin.finder.convert.od odVar = rVarS0 instanceof com.tencent.mm.plugin.finder.convert.od ? (com.tencent.mm.plugin.finder.convert.od) rVarS0 : null;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DescCommentContentUIC", "jumpFinderComment commentId=" + ah0.v.t(commentId2) + ",fullConvert=" + odVar, null);
        if (odVar != null) {
            com.tencent.mm.plugin.finder.convert.od.x0(odVar, s0Var, baseFinderFeed, false, commentId2, null, 0, 5, false, 1500L, 0, 2, 692, null);
        }
        caVar3.D3(s0Var);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderDescCommentContentUIC$show$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
