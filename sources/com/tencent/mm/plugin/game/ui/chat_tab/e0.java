package com.tencent.mm.plugin.game.ui.chat_tab;

import android.database.Cursor;
import com.tencent.mm.plugin.game.ui.message.InteractiveMsgMRecycleView;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public final class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameMsgNoticeFragment f132823d;

    public e0(GameMsgNoticeFragment gameMsgNoticeFragment) {
        this.f132823d = gameMsgNoticeFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.game.model.o1 o1VarGa = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga();
        GameMsgNoticeFragment gameMsgNoticeFragment = this.f132823d;
        Cursor cursorG1 = o1VarGa.G1(1, gameMsgNoticeFragment.f132701p, gameMsgNoticeFragment.f132702q);
        if (cursorG1 == null || cursorG1.getCount() == 0) {
            return;
        }
        InteractiveMsgMRecycleView interactiveMsgMRecycleView = this.f132823d.f132696h;
        if (interactiveMsgMRecycleView == null) {
            kotlin.jvm.internal.o.o("gameInteractiveMsgView");
            throw null;
        }
        com.tencent.mm.plugin.game.ui.message.f0 f0Var = interactiveMsgMRecycleView.getmAdapter();
        kotlin.jvm.internal.o.e(f0Var, "null cannot be cast to non-null type com.tencent.mm.plugin.game.ui.message.InteractiveMsgMRecycleView.InteractiveMsgAdapter");
        LinkedList linkedList = new LinkedList();
        if (cursorG1.moveToFirst()) {
            do {
                com.tencent.mm.plugin.game.model.e1 e1Var = new com.tencent.mm.plugin.game.model.e1();
                e1Var.convertFrom(cursorG1);
                String field_quickResponseContentId = e1Var.field_quickResponseContentId;
                kotlin.jvm.internal.o.f(field_quickResponseContentId, "field_quickResponseContentId");
                if (field_quickResponseContentId.length() > 0) {
                    InteractiveMsgMRecycleView interactiveMsgMRecycleView2 = this.f132823d.f132696h;
                    if (interactiveMsgMRecycleView2 == null) {
                        kotlin.jvm.internal.o.o("gameInteractiveMsgView");
                        throw null;
                    }
                    if (!interactiveMsgMRecycleView2.getQuickReplyList().contains(e1Var.field_quickResponseContentId)) {
                        InteractiveMsgMRecycleView interactiveMsgMRecycleView3 = this.f132823d.f132696h;
                        if (interactiveMsgMRecycleView3 == null) {
                            kotlin.jvm.internal.o.o("gameInteractiveMsgView");
                            throw null;
                        }
                        interactiveMsgMRecycleView3.getQuickReplyList().add(e1Var.field_quickResponseContentId);
                    }
                }
                linkedList.add(e1Var);
            } while (cursorG1.moveToNext());
        }
        cursorG1.close();
        ((rd5.t0) rd5.t0.f344539d).B(new com.tencent.mm.plugin.game.ui.message.e0(f0Var, linkedList));
        GameMsgNoticeFragment gameMsgNoticeFragment2 = this.f132823d;
        gameMsgNoticeFragment2.f132701p += gameMsgNoticeFragment2.f132702q;
    }
}
