package gq;

import android.content.Context;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes10.dex */
public final class o implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f255239a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f255240b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IEmojiInfo f255241c;

    public o(p pVar, Context context, IEmojiInfo iEmojiInfo) {
        this.f255239a = pVar;
        this.f255240b = context;
        this.f255241c = iEmojiInfo;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            p.c(this.f255239a, this.f255240b, this.f255241c);
        }
    }
}
