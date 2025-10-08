package bl2;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.shortcuts.FinderShortcutReceiver;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;
import oh5.f0;

/* loaded from: classes8.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p f16927d;

    /* renamed from: e */
    public final /* synthetic */ Context f16928e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(p pVar, Context context) {
        super(0);
        this.f16927d = pVar;
        this.f16928e = context;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        Object objM311constructorimpl;
        String str;
        String str2;
        Context context = this.f16928e;
        p pVar = this.f16927d;
        pVar.getClass();
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(fv4.a.a(context.getResources(), R.raw.icon_finder_shortcuts, 3.0f));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            objM311constructorimpl = null;
        }
        Bitmap bitmap = (Bitmap) objM311constructorimpl;
        if (bitmap != null) {
            String string = context.getResources().getString(R.string.ndo);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            Intent intent = new Intent("com.tencent.mm.action.WX_SHORTCUT");
            intent.putExtra("type", 5);
            intent.setPackage(context.getPackageName());
            intent.addFlags(67108864);
            Intent intent2 = new Intent("com.android.launcher.action.INSTALL_SHORTCUT");
            intent2.putExtra("android.intent.extra.shortcut.NAME", string);
            intent2.putExtra("duplicate", false);
            intent2.putExtra("android.intent.extra.shortcut.INTENT", intent);
            intent2.putExtra("android.intent.extra.shortcut.ICON", bitmap);
            intent2.putExtra("shortcut_is_adaptive_icon", true);
            if (((Intent) intent2.getParcelableExtra("android.intent.extra.shortcut.INTENT")) != null) {
                oh5.l lVarFa = p.fa(pVar, 0, 1, null);
                str2 = (String) lVarFa.f319907d;
                str = (String) lVarFa.f319908e;
            } else {
                str = null;
                str2 = null;
            }
            try {
                ((l90.e) ((m90.h) n0.c(m90.h.class))).getClass();
                qi1.c.b(context, intent2, str, str2, false, FinderShortcutReceiver.class);
                m2.j("FinderShortcutsService", "add shortcut success", null);
            } catch (IllegalStateException e16) {
                m2.e("FinderShortcutsService", e16.toString(), null);
            }
        }
        return f0.f319900a;
    }
}
