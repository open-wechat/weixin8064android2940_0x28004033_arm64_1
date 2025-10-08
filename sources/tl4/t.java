package tl4;

import android.widget.EditText;
import java.io.Serializable;

/* loaded from: classes13.dex */
public class t implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public int f365717d;

    /* renamed from: e, reason: collision with root package name */
    public int f365718e;

    public t(int i16, int i17) {
        this.f365717d = i16;
        this.f365718e = i17;
        if (i16 > i17) {
            this.f365718e = i16;
            this.f365717d = i17;
        }
    }

    public boolean a() {
        return this.f365717d == this.f365718e;
    }

    public t b(int i16, int i17) {
        this.f365717d = Math.max(0, this.f365717d - i16);
        this.f365718e += i17;
        return this;
    }

    public String toString() {
        return "[" + this.f365717d + ", " + this.f365718e + "]";
    }

    public t(EditText editText) {
        this(editText.getSelectionStart(), editText.getSelectionEnd());
    }
}
