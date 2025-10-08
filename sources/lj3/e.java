package lj3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import bv4.n0;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.emoji.decode.MMGIFJNIFactory;
import com.tencent.mm.feature.emoji.api.d6;
import com.tencent.mm.feature.emoji.b1;
import com.tencent.mm.storage.emotion.EmojiInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class e extends a {

    /* renamed from: e, reason: collision with root package name */
    public final IEmojiInfo f298372e;

    /* renamed from: f, reason: collision with root package name */
    public rp.d f298373f;

    /* renamed from: g, reason: collision with root package name */
    public Bitmap f298374g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(IEmojiInfo emojiInfo, Matrix matrix) {
        super(matrix);
        o.g(emojiInfo, "emojiInfo");
        o.g(matrix, "matrix");
        this.f298372e = emojiInfo;
    }

    @Override // lj3.a
    public long a(long j16) {
        return super.a(j16);
    }

    @Override // lj3.a
    public void b() {
        rp.d dVar = this.f298373f;
        if (dVar != null) {
            dVar.destroy();
        } else {
            o.o("decoder");
            throw null;
        }
    }

    @Override // lj3.a
    public void c(Canvas canvas, Paint paint) {
        o.g(canvas, "canvas");
        o.g(paint, "paint");
        if (g()) {
            canvas.save();
            canvas.concat(this.f298357a);
            Bitmap bitmap = this.f298374g;
            if (bitmap != null) {
                o.d(bitmap);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
            }
            canvas.restore();
        }
    }

    @Override // lj3.a
    public void d() {
        IEmojiInfo emojiInfo = this.f298372e;
        emojiInfo.X0();
        ((b1) ((d6) n0.c(d6.class))).getClass();
        o.g(emojiInfo, "emojiInfo");
        this.f298373f = MMGIFJNIFactory.INSTANCE.getDecoder((EmojiInfo) emojiInfo);
    }

    @Override // lj3.a
    public long e() {
        rp.d dVar = this.f298373f;
        if (dVar == null) {
            o.o("decoder");
            throw null;
        }
        dVar.c();
        rp.d dVar2 = this.f298373f;
        if (dVar2 == null) {
            o.o("decoder");
            throw null;
        }
        this.f298374g = dVar2.getFrame();
        if (this.f298373f != null) {
            return r0.a();
        }
        o.o("decoder");
        throw null;
    }

    @Override // lj3.a
    public void f(long j16) {
        this.f298360d = j16;
        if (g()) {
            rp.d dVar = this.f298373f;
            if (dVar == null) {
                o.o("decoder");
                throw null;
            }
            dVar.seekTo(j16);
            rp.d dVar2 = this.f298373f;
            if (dVar2 != null) {
                this.f298374g = dVar2.getFrame();
            } else {
                o.o("decoder");
                throw null;
            }
        }
    }
}
