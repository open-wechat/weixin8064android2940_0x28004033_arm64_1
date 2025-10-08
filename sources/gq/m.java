package gq;

import android.content.Context;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes10.dex */
public final class m implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f255230a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f255231b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IEmojiInfo f255232c;

    public m(p pVar, Context context, IEmojiInfo iEmojiInfo) {
        this.f255230a = pVar;
        this.f255231b = context;
        this.f255232c = iEmojiInfo;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            p.c(this.f255230a, this.f255231b, this.f255232c);
        }
    }
}
