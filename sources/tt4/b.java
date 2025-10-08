package tt4;

import android.content.Context;
import android.content.DialogInterface;
import bv4.n0;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.p6;
import com.tencent.mm.feature.emoji.t3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import vj.c0;

/* loaded from: classes9.dex */
public final class b implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IEmojiInfo f367004d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f367005e;

    public b(IEmojiInfo iEmojiInfo, Context context) {
        this.f367004d = iEmojiInfo;
        this.f367005e = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        String groupId = this.f367004d.getGroupId();
        o.f(groupId, "getGroupId(...)");
        c0 c0Var = new c0(groupId);
        c0Var.f383223f = 20;
        p6 p6Var = (p6) n0.c(p6.class);
        if (p6Var == null) {
            m2.e("MicroMsg.SimilarEmoji", "emoticon liteapp service not found", null);
        } else {
            ((t3) p6Var).aa(this.f367005e, c0Var);
        }
        dialogInterface.cancel();
    }
}
