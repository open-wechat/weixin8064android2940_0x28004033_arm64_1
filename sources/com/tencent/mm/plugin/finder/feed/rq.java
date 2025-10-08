package com.tencent.mm.plugin.finder.feed;

import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.sw0;

/* loaded from: classes9.dex */
public final class rq implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ vq f103083d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.c0 f103084e;

    /* renamed from: f */
    public final /* synthetic */ LinkedList f103085f;

    /* renamed from: g */
    public final /* synthetic */ int f103086g;

    /* renamed from: h */
    public final /* synthetic */ int f103087h;

    public rq(vq vqVar, kotlin.jvm.internal.c0 c0Var, LinkedList linkedList, int i16, int i17) {
        this.f103083d = vqVar;
        this.f103084e = c0Var;
        this.f103085f = linkedList;
        this.f103086g = i16;
        this.f103087h = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kotlin.jvm.internal.c0 c0Var = this.f103084e;
        boolean z16 = c0Var.f292771d;
        vq vqVar = this.f103083d;
        vqVar.getClass();
        StringBuilder sb6 = new StringBuilder("firstPage ");
        sb6.append(z16);
        sb6.append(", get activity list ");
        LinkedList linkedList = this.f103085f;
        sb6.append(linkedList.size());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelectPresenter", sb6.toString(), null);
        ArrayList arrayList = vqVar.f105065g;
        if (z16) {
            arrayList.clear();
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(linkedList, 10));
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new sf2.v((sw0) it.next()));
        }
        arrayList.addAll(arrayList2);
        br brVar = vqVar.f105066h;
        if (brVar != null) {
            boolean z17 = vqVar.f105063e;
            int size = linkedList.size();
            boolean z18 = this.f103087h > 0;
            boolean z19 = c0Var.f292771d;
            brVar.f100549p = z18;
            FrameLayout frameLayout = brVar.f100548o;
            if (frameLayout == null) {
                kotlin.jvm.internal.o.o("progressContainer");
                throw null;
            }
            frameLayout.setVisibility(8);
            ProgressBar progressBar = brVar.f100546m;
            if (progressBar == null) {
                kotlin.jvm.internal.o.o("progressBar");
                throw null;
            }
            progressBar.setVisibility(8);
            TextView textView = brVar.f100547n;
            if (textView == null) {
                kotlin.jvm.internal.o.o("retryTextView");
                throw null;
            }
            textView.setVisibility(8);
            WxRecyclerAdapter wxRecyclerAdapter = brVar.f100551r;
            if (wxRecyclerAdapter != null) {
                if (z19) {
                    wxRecyclerAdapter.notifyDataSetChanged();
                } else {
                    wxRecyclerAdapter.notifyItemRangeInserted(this.f103086g + 1, size);
                }
            }
            if (z17) {
                s65.q3 q3Var = new s65.q3(0);
                q3Var.f352593f = brVar.f100549p;
                q3Var.f352595h = size;
                if (size > 0) {
                    q3Var.f352594g = false;
                }
                RefreshLoadMoreLayout refreshLoadMoreLayout = brVar.f100545i;
                if (refreshLoadMoreLayout != null) {
                    refreshLoadMoreLayout.onPreFinishLoadMoreSmooth(q3Var);
                    return;
                } else {
                    kotlin.jvm.internal.o.o("rlLayout");
                    throw null;
                }
            }
            RefreshLoadMoreLayout refreshLoadMoreLayout2 = brVar.f100545i;
            if (refreshLoadMoreLayout2 == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout2.P(0);
            if (brVar.f100549p) {
                return;
            }
            RefreshLoadMoreLayout refreshLoadMoreLayout3 = brVar.f100545i;
            if (refreshLoadMoreLayout3 != null) {
                RefreshLoadMoreLayout.I(refreshLoadMoreLayout3, null, 1, null);
            } else {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
        }
    }
}
