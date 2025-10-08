package ul4;

import android.view.View;
import com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText;

/* loaded from: classes13.dex */
public class d {

    /* renamed from: a */
    public final WXRTEditText f374075a;

    /* renamed from: b */
    public final WXRTEditText f374076b;

    /* renamed from: c */
    public final WXRTEditText f374077c;

    /* renamed from: d */
    public WXRTEditText f374078d;

    /* renamed from: e */
    public int f374079e;

    /* renamed from: f */
    public View f374080f;

    public d() {
        this.f374075a = null;
        this.f374076b = null;
        this.f374077c = null;
        this.f374078d = null;
        this.f374079e = 0;
        this.f374080f = null;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("NoteRTEInfo{rteBody=");
        WXRTEditText wXRTEditText = this.f374075a;
        sb6.append(wXRTEditText != null ? Integer.valueOf(wXRTEditText.hashCode()) : null);
        sb6.append(", rtePre=");
        WXRTEditText wXRTEditText2 = this.f374076b;
        sb6.append(wXRTEditText2 != null ? Integer.valueOf(wXRTEditText2.hashCode()) : null);
        sb6.append(", rteNext=");
        WXRTEditText wXRTEditText3 = this.f374077c;
        sb6.append(wXRTEditText3 != null ? Integer.valueOf(wXRTEditText3.hashCode()) : null);
        sb6.append(", rteInterval=");
        WXRTEditText wXRTEditText4 = this.f374078d;
        sb6.append(wXRTEditText4 != null ? Integer.valueOf(wXRTEditText4.hashCode()) : null);
        sb6.append('}');
        return sb6.toString();
    }

    public d(WXRTEditText wXRTEditText) {
        this.f374075a = null;
        this.f374076b = null;
        this.f374077c = null;
        this.f374078d = null;
        this.f374079e = 0;
        this.f374080f = null;
        this.f374075a = wXRTEditText;
    }

    public d(WXRTEditText wXRTEditText, WXRTEditText wXRTEditText2) {
        this.f374075a = null;
        this.f374076b = null;
        this.f374077c = null;
        this.f374078d = null;
        this.f374079e = 0;
        this.f374080f = null;
        this.f374076b = wXRTEditText;
        this.f374077c = wXRTEditText2;
    }
}
