package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.api.IEmojiInfo;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class d1 implements mq.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f97587a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f97588b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f97589c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f97590d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f97591e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l1 f97592f;

    public d1(sf2.y0 y0Var, ViewGroup viewGroup, View view, View view2, View view3, l1 l1Var) {
        this.f97587a = y0Var;
        this.f97588b = viewGroup;
        this.f97589c = view;
        this.f97590d = view2;
        this.f97591e = view3;
        this.f97592f = l1Var;
    }

    @Override // mq.b
    public void a(int i16) {
        sf2.y0 y0Var = this.f97587a;
        IEmojiInfo iEmojiInfo = y0Var.f355670r;
        boolean z16 = iEmojiInfo != null && iEmojiInfo.H0();
        ViewGroup viewGroup = this.f97588b;
        if (z16 || i16 == 1) {
            viewGroup.setVisibility(8);
            return;
        }
        l1 l1Var = this.f97592f;
        if (i16 == 0) {
            viewGroup.setVisibility(0);
            View view = this.f97589c;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderCommentConvert$setCommentEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/convert/FinderCommentConvert$setCommentEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f97590d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderCommentConvert$setCommentEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/convert/FinderCommentConvert$setCommentEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = this.f97591e;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderCommentConvert$setCommentEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/convert/FinderCommentConvert$setCommentEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            l1.n(l1Var);
            Object[] objArr = new Object[3];
            objArr[0] = ah0.v.t(y0Var.f355659d.y0());
            objArr[1] = Integer.valueOf(i16);
            IEmojiInfo iEmojiInfo2 = y0Var.f355670r;
            String md52 = iEmojiInfo2 != null ? iEmojiInfo2.getMd5() : null;
            objArr[2] = md52 != null ? md52 : "";
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentConvert", "commendId %s emojiStatus %d md5 %s", objArr);
            return;
        }
        if (i16 != -1) {
            IEmojiInfo iEmojiInfo3 = y0Var.f355670r;
            if ((iEmojiInfo3 == null || iEmojiInfo3.H0()) ? false : true) {
                l1.n(l1Var);
                Object[] objArr2 = new Object[3];
                objArr2[0] = ah0.v.t(y0Var.f355659d.y0());
                objArr2[1] = Integer.valueOf(i16);
                IEmojiInfo iEmojiInfo4 = y0Var.f355670r;
                String md53 = iEmojiInfo4 != null ? iEmojiInfo4.getMd5() : null;
                objArr2[2] = md53 != null ? md53 : "";
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentConvert", "commendId %s emojiStatus %d md5 %s not Exist", objArr2);
                return;
            }
            return;
        }
        viewGroup.setVisibility(0);
        View view4 = this.f97589c;
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderCommentConvert$setCommentEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/convert/FinderCommentConvert$setCommentEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view5 = this.f97590d;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(0);
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/convert/FinderCommentConvert$setCommentEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/finder/convert/FinderCommentConvert$setCommentEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view6 = this.f97591e;
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(0);
        Collections.reverse(arrayList6);
        ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/convert/FinderCommentConvert$setCommentEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(view6, "com/tencent/mm/plugin/finder/convert/FinderCommentConvert$setCommentEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        l1.n(l1Var);
        Object[] objArr3 = new Object[3];
        objArr3[0] = ah0.v.t(y0Var.f355659d.y0());
        objArr3[1] = Integer.valueOf(i16);
        IEmojiInfo iEmojiInfo5 = y0Var.f355670r;
        String md54 = iEmojiInfo5 != null ? iEmojiInfo5.getMd5() : null;
        objArr3[2] = md54 != null ? md54 : "";
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentConvert", "commendId %s emojiStatus %d md5 %s", objArr3);
    }
}
