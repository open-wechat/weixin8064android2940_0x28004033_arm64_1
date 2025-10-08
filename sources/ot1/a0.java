package ot1;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes10.dex */
public class a0 implements xu0.k {

    /* renamed from: a, reason: collision with root package name */
    public c0 f322221a;

    public a0(y yVar) {
    }

    @Override // xu0.k
    public void a(String str, View view, Bitmap bitmap, Object... objArr) {
        m2.j("MicroMsg.emoji.EmojiStoreVpHeaderAdapter", "onImageLoadComplete url:%s", str);
        x3.h(new z(this));
    }
}
