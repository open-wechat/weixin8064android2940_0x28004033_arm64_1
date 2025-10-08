package com.tencent.mm.ui.chatting;

import android.content.Intent;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SetRecvTmpMsgOptionEvent;
import dl.du;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.LinkedList;
import wq4.z34;

/* loaded from: classes9.dex */
public class r0 implements tw4.c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b6 f190078a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v0 f190079b;

    public r0(v0 v0Var, b6 b6Var) {
        this.f190079b = v0Var;
        this.f190078a = b6Var;
    }

    @Override // tw4.c1
    public void l(int i16) {
        v0 v0Var = this.f190079b;
        b6 b6Var = this.f190078a;
        if (i16 == 0) {
            Intent intent = new Intent();
            try {
                intent.putExtra("rawUrl", String.format(v0.f190245f, URLEncoder.encode(b6Var.f186851a, rv.f32703b), URLEncoder.encode(b6Var.f186852b, rv.f32703b), Long.valueOf(b6Var.f186853c.P0()), Integer.valueOf((int) (b6Var.f186853c.getCreateTime() / 1000)), 42));
                intent.putExtra("show_bottom", false);
                intent.putExtra("showShare", false);
                oq4.l.j(v0Var.f190247e.g(), "webview", ".ui.tools.WebViewUI", intent, null);
                return;
            } catch (UnsupportedEncodingException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppSpamClickListener", "exception in expore, %s", e16.getMessage());
                return;
            }
        }
        if (i16 != 1) {
            return;
        }
        String str = b6Var.f186851a;
        String str2 = b6Var.f186852b;
        nt0.n8.e().a(i51.c.CTRL_INDEX, v0Var);
        z34 z34Var = new z34();
        z34Var.f415722f = 1;
        z34Var.f415720d = b6Var.f186852b;
        z34Var.f415721e = "";
        LinkedList linkedList = new LinkedList();
        linkedList.add(z34Var);
        SetRecvTmpMsgOptionEvent setRecvTmpMsgOptionEvent = new SetRecvTmpMsgOptionEvent();
        String str3 = b6Var.f186851a;
        du duVar = setRecvTmpMsgOptionEvent.f52111g;
        duVar.f212657a = str3;
        duVar.f212658b = linkedList;
        if (setRecvTmpMsgOptionEvent.e()) {
            v0Var.f190246d = tw4.e1.P(v0Var.f190247e.g(), v0Var.f190247e.q().getString(R.string.f46545yv), v0Var.f190247e.q().getString(R.string.f46576zq), true, true, new q0(this));
        }
    }
}
