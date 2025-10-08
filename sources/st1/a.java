package st1;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public Rect f358852a;

    /* renamed from: b, reason: collision with root package name */
    public int f358853b;

    /* renamed from: c, reason: collision with root package name */
    public int f358854c;

    /* renamed from: d, reason: collision with root package name */
    public Bitmap f358855d;

    public a(String inputPath, String outputPath) {
        o.g(inputPath, "inputPath");
        o.g(outputPath, "outputPath");
        this.f358852a = new Rect();
    }

    public boolean a() {
        if (this.f358853b <= 0 || this.f358854c <= 0) {
            m2.e("MicoMsg.EmojiGenerator", "emoji size invalid", null);
            return false;
        }
        if (this.f358852a.width() <= 0 || this.f358852a.height() <= 0) {
            m2.e("MicoMsg.EmojiGenerator", "crop size invalid", null);
            return false;
        }
        Rect rect = this.f358852a;
        if (rect.left + rect.width() > this.f358853b) {
            m2.e("MicoMsg.EmojiGenerator", "crop width large than output size", null);
            return false;
        }
        Rect rect2 = this.f358852a;
        if (rect2.top + rect2.height() <= this.f358854c) {
            return true;
        }
        m2.e("MicoMsg.EmojiGenerator", "crop height large than output size", null);
        return false;
    }

    public abstract Object b(Continuation continuation);
}
