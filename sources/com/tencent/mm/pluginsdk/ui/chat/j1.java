package com.tencent.mm.pluginsdk.ui.chat;

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.component.LoadableTextView;
import com.tencent.mm.ui.chatting.component.kk;
import com.tencent.mm.ui.chatting.component.nj;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Matcher;

/* loaded from: classes7.dex */
public class j1 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final List f180061d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180062e;

    public j1(ChatFooter chatFooter) {
        this.f180062e = chatFooter;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        ChatFooter chatFooter = this.f180062e;
        Editable text = chatFooter.f179719m.getText();
        List list = this.f180061d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            text.removeSpan((ForegroundColorSpan) it.next());
        }
        ((LinkedList) list).clear();
        String text2 = chatFooter.f179719m.getText().toString();
        ((mh4.t0) bv4.n0.c(mh4.t0.class)).getClass();
        Matcher matcher = com.tencent.mm.pluginsdk.ui.span.z.f180870u.matcher(text2);
        while (matcher.find()) {
            int iStart = matcher.start();
            int iEnd = matcher.end();
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(chatFooter.getResources().getColor(R.color.Link_100));
            ((LinkedList) list).add(foregroundColorSpan);
            text.setSpan(foregroundColorSpan, iStart, iEnd, 33);
        }
        j4 j4Var = chatFooter.D2;
        if (j4Var != null && j4Var.a() != null) {
            kk kkVar = (kk) ((hx4.c2) chatFooter.D2.a().f315255c.a(hx4.c2.class));
            kkVar.getClass();
            kotlin.jvm.internal.o.g(text2, "text");
            if (!kotlin.jvm.internal.o.b(text2, kkVar.f187687u)) {
                boolean z16 = text2.length() == 0;
                Runnable runnable = kkVar.f187692z;
                com.tencent.mm.sdk.platformtools.q3 q3Var = kkVar.f187691y;
                if (z16) {
                    kkVar.q0(nj.f187856d);
                    q3Var.removeCallbacks(runnable);
                    LoadableTextView loadableTextView = kkVar.f187679m;
                    if (loadableTextView == null) {
                        kotlin.jvm.internal.o.o("resultTv");
                        throw null;
                    }
                    loadableTextView.setOriginText("");
                } else if (!kotlin.jvm.internal.o.b(text2, kkVar.f187686t) && kkVar.j0() != -1) {
                    kkVar.q0(nj.f187857e);
                    q3Var.removeCallbacks(runnable);
                    q3Var.postDelayed(runnable, 300L);
                }
                kkVar.f187687u = text2;
            }
        }
        if (chatFooter.Q2) {
            chatFooter.f179719m.setHint("");
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
