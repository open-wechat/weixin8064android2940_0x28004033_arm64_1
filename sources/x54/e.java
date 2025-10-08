package x54;

import android.content.Context;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import c75.s0;
import com.tencent.mm.plugin.textstatus.ui.card.TextStatusCardFeedUIC;
import d05.z;
import kotlin.jvm.internal.o;
import s44.m0;

/* loaded from: classes10.dex */
public final class e implements m0 {

    /* renamed from: a */
    public final /* synthetic */ h f420879a;

    /* renamed from: b */
    public final /* synthetic */ d f420880b;

    /* renamed from: c */
    public final /* synthetic */ s0 f420881c;

    /* renamed from: d */
    public final /* synthetic */ RelativeLayout f420882d;

    public e(h hVar, d dVar, s0 s0Var, RelativeLayout relativeLayout) {
        this.f420879a = hVar;
        this.f420880b = dVar;
        this.f420881c = s0Var;
        this.f420882d = relativeLayout;
    }

    @Override // s44.m0
    public final void a(int i16, Object obj) {
        m0 m0Var = this.f420879a.f420887e;
        if (m0Var != null) {
            m0Var.a(i16, obj);
        }
        if (i16 == 2 && o.b(obj, Boolean.TRUE)) {
            String str = this.f420880b.f420878d.field_UserName;
            if (str == null ? false : o.b(str, tf1.a.a())) {
                return;
            }
            Context context = this.f420881c.f20431e;
            o.f(context, "getContext(...)");
            z zVar = z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            TextStatusCardFeedUIC textStatusCardFeedUIC = (TextStatusCardFeedUIC) zVar.a((AppCompatActivity) context).a(TextStatusCardFeedUIC.class);
            if (textStatusCardFeedUIC != null) {
                textStatusCardFeedUIC.G3(this.f420882d, 0, 0, false);
            }
        }
    }
}
