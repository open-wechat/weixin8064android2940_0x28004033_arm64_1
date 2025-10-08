package gq;

import android.content.Context;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes10.dex */
public final class l implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f255227a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f255228b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IEmojiInfo f255229c;

    public l(p pVar, Context context, IEmojiInfo iEmojiInfo) {
        this.f255227a = pVar;
        this.f255228b = context;
        this.f255229c = iEmojiInfo;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            p.c(this.f255227a, this.f255228b, this.f255229c);
        }
    }
}
