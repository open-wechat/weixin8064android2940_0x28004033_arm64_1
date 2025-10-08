package vt4;

import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.i0;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.pluginsdk.ui.chat.i8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.search.data.SimilarEmojiQueryModel;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.ui.pb;
import cu1.h;
import dq.z0;
import gq.j0;
import gq.p;
import kotlin.jvm.internal.o;
import o35.a0;
import qt1.s;
import rg0.j1;
import vj.y9;

/* loaded from: classes10.dex */
public final class b extends i0 {

    /* renamed from: f */
    public final Context f386136f;

    /* renamed from: g */
    public final SimilarEmojiQueryModel f386137g;

    /* renamed from: h */
    public final di5.a f386138h;

    /* renamed from: i */
    public final a0 f386139i;

    /* renamed from: m */
    public final g f386140m;

    /* renamed from: n */
    public boolean f386141n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context mContext, SimilarEmojiQueryModel model, di5.a dismiss) {
        super(mContext, R.style.fd);
        o.g(mContext, "mContext");
        o.g(model, "model");
        o.g(dismiss, "dismiss");
        this.f386136f = mContext;
        this.f386137g = model;
        this.f386138h = dismiss;
        g gVar = new g(new pb(mContext, R.style.fn), this);
        this.f386140m = gVar;
        v(1);
        Context context = getContext();
        o.f(context, "getContext(...)");
        this.f386139i = new a0(context);
        boolean zA = model.a();
        a aVar = gVar.f386151f;
        if (zA) {
            EmojiInfo emojiInfoN = ((h) ((gz.g) ((s) n0.c(s.class))).aa()).N(model.f182667e);
            o.d(emojiInfoN);
            aVar.C(emojiInfoN);
        } else {
            aVar.getClass();
            aVar.F(new EmojiInfo());
        }
        aVar.f386133g = false;
        aVar.v(aVar.getItemCount(), new z0(105));
        aVar.notifyDataSetChanged();
        j0 j0Var = aVar.f255293f;
        o.e(j0Var, "null cannot be cast to non-null type com.tencent.mm.search.logic.SimilarEmojiPanelClickListener");
        ((tt4.c) j0Var).f367006i = model;
        j0 j0Var2 = aVar.f255293f;
        o.e(j0Var2, "null cannot be cast to non-null type com.tencent.mm.emoji.panel.adapter.EmojiPanelClickListener");
        ((p) j0Var2).f255247d = model.f182675p;
        ((st4.b) gVar.f386150e).a(model, new d(gVar, model));
        gVar.f386152g.setLoadMoreCall(new e(gVar, model));
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        m2.j("MicroMsg.SimilarEmoji", "dialog dismiss", null);
        super.dismiss();
        this.f386138h.invoke();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev5) {
        o.g(ev5, "ev");
        boolean zA = false;
        if (ev5.getActionMasked() == 0) {
            this.f386141n = false;
        }
        a0 a0Var = this.f386139i;
        a0Var.b(ev5);
        int i16 = a0Var.f316372h;
        if (i16 != 1 && i16 != 2) {
            zA = a0Var.a(ev5);
        }
        if (!zA) {
            return super.dispatchTouchEvent(ev5);
        }
        if (!this.f386141n) {
            MotionEvent motionEventObtain = MotionEvent.obtain(ev5);
            motionEventObtain.setAction(3);
            super.dispatchTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            this.f386141n = true;
        }
        return true;
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.f386140m);
        StringBuilder sb6 = new StringBuilder("dialog onCreate ");
        SimilarEmojiQueryModel similarEmojiQueryModel = this.f386137g;
        sb6.append(similarEmojiQueryModel);
        m2.j("MicroMsg.SimilarEmoji", sb6.toString(), null);
        i8 i8Var = similarEmojiQueryModel.f182675p;
        if (i8Var != null) {
            tt4.a.f367003a = null;
            int i16 = ChatFooterPanel.f179466e;
            tt4.d dVar = new tt4.d(1);
            tt4.a.f367003a = dVar;
            dVar.f255247d = i8Var;
        }
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void onStop() {
        m2.j("MicroMsg.SimilarEmoji", "dialog onStop", null);
        super.onStop();
        st4.b bVar = (st4.b) this.f386140m.f386150e;
        bVar.f358961d = null;
        j1.n().f345592b.s(3793, bVar);
        j1.n().f345592b.c(3793);
        tt4.d dVar = tt4.a.f367003a;
        if (dVar != null) {
            dVar.f255247d = null;
        }
        tt4.a.f367003a = null;
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void setContentView(View view) {
        o.g(view, "view");
        Window window = getWindow();
        Context context = this.f386136f;
        if (context.getResources().getConfiguration().orientation == 2) {
            o.d(window);
            window.setGravity(5);
            window.setWindowAnimations(R.style.ot);
        } else {
            o.d(window);
            window.setGravity(80);
            window.setWindowAnimations(R.style.dq);
        }
        window.getDecorView().setPadding(0, 0, 0, 0);
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (context.getResources().getConfiguration().orientation == 2) {
            attributes.width = -2;
            attributes.height = -1;
        } else {
            attributes.width = -1;
            attributes.height = -2;
        }
        window.setAttributes(attributes);
        setContentView(view, new ViewGroup.LayoutParams(-1, y9.a(getContext()) + (getContext().getResources().getDimensionPixelOffset(R.dimen.dj) * 1)));
        Window window2 = getWindow();
        o.d(window2);
        window2.setLayout(-1, -2);
    }
}
