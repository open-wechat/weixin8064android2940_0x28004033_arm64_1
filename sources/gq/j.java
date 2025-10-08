package gq;

import android.content.Context;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes10.dex */
public final class j implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f255223a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f255224b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IEmojiInfo f255225c;

    public j(p pVar, Context context, IEmojiInfo iEmojiInfo) {
        this.f255223a = pVar;
        this.f255224b = context;
        this.f255225c = iEmojiInfo;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            p.c(this.f255223a, this.f255224b, this.f255225c);
        }
    }
}
