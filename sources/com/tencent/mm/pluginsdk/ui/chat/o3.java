package com.tencent.mm.pluginsdk.ui.chat;

import android.content.res.Resources;
import android.widget.OverScroller;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class o3 implements y4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180152d;

    public o3(ChatFooter chatFooter) {
        this.f180152d = chatFooter;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.y4
    public void r(float f16, boolean z16) throws Resources.NotFoundException {
        if (z16) {
            ChatFooter chatFooter = this.f180152d;
            s65.f0 f0Var = (s65.f0) chatFooter.f179701i;
            OverScroller overScroller = f0Var.f352422j;
            if (!overScroller.isFinished()) {
                overScroller.forceFinished(true);
            }
            if (f0Var.f352431s != 0) {
                f0Var.d(0);
                com.tencent.mm.pluginsdk.ui.m1 m1Var = f0Var.f352417e;
                if (m1Var != null) {
                    m1Var.b(false);
                }
            }
            chatFooter.y0(chatFooter.getKeyBordHeightPX());
            ChattingScrollLayout chattingScrollLayout = chatFooter.Q1;
            if (chattingScrollLayout != null) {
                ((LinkedList) chattingScrollLayout.f179823r).remove(this);
            }
        }
    }
}
