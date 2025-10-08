package up;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.HashMap;
import pj0.o;
import yp.i;
import yp.j;
import yp.p;
import yp.q;
import yp.r;

/* loaded from: classes10.dex */
public final class h {

    /* renamed from: a */
    public static final h f374649a = new h();

    /* renamed from: b */
    public static final HashMap f374650b = new HashMap();

    /* renamed from: c */
    public static final o f374651c;

    /* renamed from: d */
    public static boolean f374652d;

    static {
        o oVar = new o(new qj0.g(new f(), new qj0.h(5, 5), 2, "EmojiLoader"));
        f374651c = oVar;
        oVar.g(new g());
    }

    public final zp.f a(EmojiInfo emojiInfo) {
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        zp.f fVar = (zp.f) f374650b.get(emojiInfo.getMd5() + "_cover");
        return fVar == null ? new zp.b(emojiInfo) : fVar;
    }

    public final void b(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        m2.j("MicroMsg.EmojiLoader", "cancel: " + view, null);
        r rVar = (r) view.getTag(R.id.dbt);
        if (rVar != null) {
            rVar.a();
        }
    }

    public final yp.g c(EmojiInfo emojiInfo, q qVar) {
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        yp.g gVar = new yp.g(emojiInfo, qVar);
        r.g(gVar, false, 1, null);
        return gVar;
    }

    public final i d(EmojiInfo emojiInfo, ImageView view, Drawable drawable) {
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        kotlin.jvm.internal.o.g(view, "view");
        i iVar = new i(emojiInfo, view, drawable);
        r.g(iVar, false, 1, null);
        return iVar;
    }

    public final j e(EmojiInfo emojiInfo, p pVar) {
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        return f(emojiInfo, true, pVar);
    }

    public final j f(EmojiInfo emojiInfo, boolean z16, p pVar) {
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        m2.j("MicroMsg.EmojiLoader", "load emoji file " + emojiInfo.getMd5(), null);
        j jVar = new j(emojiInfo, pVar);
        jVar.f(z16);
        return jVar;
    }
}
