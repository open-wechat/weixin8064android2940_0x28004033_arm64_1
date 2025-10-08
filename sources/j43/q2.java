package j43;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.pluginsdk.ui.chat.i8;

/* loaded from: classes7.dex */
public class q2 implements i8 {

    /* renamed from: a, reason: collision with root package name */
    public final u f276749a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f276750b;

    public q2(u uVar) {
        this.f276749a = uVar;
        this.f276750b = uVar.f276767a;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void a(boolean z16, int i16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void b(IEmojiInfo iEmojiInfo) {
        if (!((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_mass_send_emoji, false)) {
            Context context = this.f276750b;
            co.a.makeText(context, context.getString(R.string.gt6), 0).show();
        } else {
            u uVar = this.f276749a;
            uVar.getClass();
            uVar.f276767a.T6(new r(uVar, iEmojiInfo));
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void c() {
    }
}
