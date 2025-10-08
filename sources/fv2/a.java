package fv2;

import com.tencent.mm.plugin.game.luggage.ipc.AddShortcutTask;
import com.tencent.mm.plugin.webview.model.h0;

/* loaded from: classes6.dex */
public class a implements h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AddShortcutTask f233838a;

    public a(AddShortcutTask addShortcutTask) {
        this.f233838a = addShortcutTask;
    }

    @Override // com.tencent.mm.plugin.webview.model.h0
    public void a(String str, boolean z16) {
        AddShortcutTask addShortcutTask = this.f233838a;
        addShortcutTask.f131158h = z16;
        addShortcutTask.c();
    }
}
