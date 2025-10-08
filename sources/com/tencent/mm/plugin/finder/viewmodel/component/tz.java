package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.finder.ui.FinderContinueWatchUI;
import com.tencent.mm.plugin.finder.view.SpringBackLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class tz implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c00 f127953d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SpringBackLayout f127954e;

    public tz(c00 c00Var, SpringBackLayout springBackLayout) {
        this.f127953d = c00Var;
        this.f127954e = springBackLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c00 c00Var = this.f127953d;
        if (c00Var.f125917g.size() > 5) {
            SpringBackLayout springBackLayout = this.f127954e;
            kotlin.jvm.internal.o.f(springBackLayout, "$springBackLayout");
            j42.a1.d(springBackLayout);
            c00Var.getClass();
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            Activity context = c00Var.getContext();
            String promptWording = c00Var.f125921n;
            com.tencent.mm.protobuf.g gVar = c00Var.f125920m;
            int i16 = c00Var.f125919i;
            j0Var.getClass();
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(promptWording, "promptWording");
            Intent intent = new Intent();
            intent.setClass(context, FinderContinueWatchUI.class);
            intent.putExtra("key_continue_prompt", promptWording);
            intent.putExtra("key_continue_lastbuf", gVar != null ? gVar.f181696a : null);
            intent.putExtra("key_continue_flag", i16);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderContinueWatchUI", "(Landroid/content/Context;Ljava/lang/String;Lcom/tencent/mm/protobuf/ByteString;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderContinueWatchUI", "(Landroid/content/Context;Ljava/lang/String;Lcom/tencent/mm/protobuf/ByteString;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }
}
