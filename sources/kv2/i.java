package kv2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.luggage.ipc.AddShortcutTask;
import com.tencent.mm.plugin.webview.luggage.e0;
import tw4.e1;

/* loaded from: classes6.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AddShortcutTask f294267d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f294268e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f294269f;

    public i(j jVar, AddShortcutTask addShortcutTask, e0 e0Var, Context context) {
        this.f294267d = addShortcutTask;
        this.f294268e = e0Var;
        this.f294269f = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        AddShortcutTask addShortcutTask = this.f294267d;
        addShortcutTask.r();
        this.f294268e.f443451i.c(new g(this));
        boolean z16 = addShortcutTask.f131158h;
        Context context = this.f294269f;
        if (z16) {
            e1.o(context, R.string.la9, R.string.f46545yv, false, new h(this));
        } else {
            co.a.makeText(context, context.getString(R.string.la8), 0).show();
        }
    }
}
