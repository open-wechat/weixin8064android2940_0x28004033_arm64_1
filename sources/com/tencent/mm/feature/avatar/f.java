package com.tencent.mm.feature.avatar;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class f extends BitmapDrawable {

    /* renamed from: f, reason: collision with root package name */
    public static final Bitmap f62045f;

    /* renamed from: a, reason: collision with root package name */
    public final String f62046a;

    /* renamed from: b, reason: collision with root package name */
    public String f62047b;

    /* renamed from: c, reason: collision with root package name */
    public volatile Bitmap f62048c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f62049d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f62050e;

    static {
        new a(null);
        Bitmap bitmapC = com.tencent.mm.sdk.platformtools.j.c(a3.f181960a.getAssets().open("avatar/default_nor_avatar.png"), is4.a.g(null));
        f62045f = bitmapC != null ? com.tencent.mm.sdk.platformtools.x.o0(bitmapC, true, bitmapC.getWidth() * 0.1f) : null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String username) {
        super(f62045f);
        kotlin.jvm.internal.o.g(username, "username");
        this.f62046a = "MicroMsg.AnyProcessAvatarAttacher.AvatarDrawable#" + hashCode();
        this.f62047b = "";
        Paint paint = new Paint();
        this.f62050e = paint;
        paint.setColor(-16777216);
        paint.setAlpha(76);
        paint.setAntiAlias(true);
        a(username);
    }

    public final void a(String value) {
        kotlin.jvm.internal.o.g(value, "value");
        String str = this.f62047b;
        m2.j(this.f62046a, "username#set, oldUsername: " + str + ", newUsername: " + value, null);
        if (!kotlin.jvm.internal.o.b(value, str)) {
            df0.a.b(new IPCString(value), k.f62062d, new l(new d(this, value, new e(this, value))));
        }
        this.f62047b = value;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        Bitmap bitmap = this.f62048c;
        if (bitmap == null) {
            bitmap = f62045f;
        }
        if (bitmap == null) {
            m2.j(this.f62046a, "draw, bitmap2Draw is null", null);
            super.draw(canvas);
            return;
        }
        Rect bounds = getBounds();
        kotlin.jvm.internal.o.f(bounds, "getBounds(...)");
        canvas.drawBitmap(bitmap, (Rect) null, bounds, getPaint());
        if (this.f62049d) {
            canvas.drawRoundRect(new RectF(bounds), bounds.width() * 0.1f, bounds.height() * 0.1f, this.f62050e);
        }
    }
}
