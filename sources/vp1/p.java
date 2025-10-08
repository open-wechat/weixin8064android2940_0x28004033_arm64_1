package vp1;

import android.widget.EditText;
import java.io.Serializable;

/* loaded from: classes13.dex */
public class p implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public int f385345d;

    /* renamed from: e, reason: collision with root package name */
    public int f385346e;

    public p(int i16, int i17) {
        this.f385345d = i16;
        this.f385346e = i17;
        if (i16 > i17) {
            this.f385346e = i16;
            this.f385345d = i17;
        }
    }

    public boolean a() {
        return this.f385345d == this.f385346e;
    }

    public String toString() {
        return "[" + this.f385345d + ", " + this.f385346e + "]";
    }

    public p(EditText editText) {
        this(editText.getSelectionStart(), editText.getSelectionEnd());
    }
}
