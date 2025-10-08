package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class h1 implements yt4.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f178008a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Intent f178009b;

    public h1(NoteEditorUI noteEditorUI, Context context, Intent intent) {
        this.f178008a = context;
        this.f178009b = intent;
    }

    @Override // yt4.l0
    public void onOp(Boolean bool) {
        if (bool.booleanValue()) {
            Activity activity = (Activity) this.f178008a;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4100);
            arrayList.add(this.f178009b);
            Collections.reverse(arrayList);
            ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/wenote/ui/nativenote/NoteEditorUI$58", "onOp", "(Ljava/lang/Boolean;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        }
    }
}
