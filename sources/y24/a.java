package y24;

import com.tencent.mm.plugin.subapp.ui.voicereminder.RemindDialog;
import java.util.ArrayList;
import nt0.b8;

/* loaded from: classes7.dex */
public class a implements b8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RemindDialog f428819a;

    public a(RemindDialog remindDialog) {
        this.f428819a = remindDialog;
    }

    @Override // nt0.b8
    public void a(String str, long j16) {
        RemindDialog remindDialog = this.f428819a;
        ((ArrayList) remindDialog.f162540e).add(str);
        remindDialog.f162541f.post(new e(remindDialog));
    }
}
