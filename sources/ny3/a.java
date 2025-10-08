package ny3;

import android.util.Size;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public IEmojiInfo f315493a;

    /* renamed from: b, reason: collision with root package name */
    public Size f315494b;

    /* renamed from: c, reason: collision with root package name */
    public String f315495c;

    /* renamed from: d, reason: collision with root package name */
    public String f315496d;

    /* renamed from: e, reason: collision with root package name */
    public int f315497e;

    public a(IEmojiInfo iEmojiInfo, Size emojiSize, String str, String text, int i16) {
        o.g(emojiSize, "emojiSize");
        o.g(text, "text");
        this.f315493a = iEmojiInfo;
        this.f315494b = emojiSize;
        this.f315495c = str;
        this.f315496d = text;
        this.f315497e = i16;
    }

    public final int a() {
        SnsMethodCalculate.markStartTimeMs("getContentType", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
        int i16 = this.f315497e;
        SnsMethodCalculate.markEndTimeMs("getContentType", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
        return i16;
    }

    public final IEmojiInfo b() {
        SnsMethodCalculate.markStartTimeMs("getEmoji", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
        IEmojiInfo iEmojiInfo = this.f315493a;
        SnsMethodCalculate.markEndTimeMs("getEmoji", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
        return iEmojiInfo;
    }

    public final String c() {
        SnsMethodCalculate.markStartTimeMs("getImage", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
        String str = this.f315495c;
        SnsMethodCalculate.markEndTimeMs("getImage", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
        return str;
    }

    public final String d() {
        SnsMethodCalculate.markStartTimeMs("getText", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
        String str = this.f315496d;
        SnsMethodCalculate.markEndTimeMs("getText", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
        return str;
    }

    public final boolean e() {
        SnsMethodCalculate.markStartTimeMs("isTextComment", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
        boolean z16 = this.f315497e == 0;
        SnsMethodCalculate.markEndTimeMs("isTextComment", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
        return z16;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
            return true;
        }
        if (!(obj instanceof a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
            return false;
        }
        a aVar = (a) obj;
        if (!o.b(this.f315493a, aVar.f315493a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
            return false;
        }
        if (!o.b(this.f315494b, aVar.f315494b)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
            return false;
        }
        if (!o.b(this.f315495c, aVar.f315495c)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
            return false;
        }
        if (!o.b(this.f315496d, aVar.f315496d)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
            return false;
        }
        int i16 = this.f315497e;
        int i17 = aVar.f315497e;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
        return i16 == i17;
    }

    public final boolean f() {
        SnsMethodCalculate.markStartTimeMs("isValid", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
        int i16 = this.f315497e;
        if (i16 != 0) {
            if (i16 != 1) {
                String str = this.f315495c;
                boolean z16 = !(str == null || str.length() == 0);
                SnsMethodCalculate.markEndTimeMs("isValid", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
                return z16;
            }
            IEmojiInfo iEmojiInfo = this.f315493a;
            if (iEmojiInfo != null) {
                o.d(iEmojiInfo);
                String md52 = iEmojiInfo.getMd5();
                if (!(md52 == null || md52.length() == 0)) {
                    z = true;
                }
            }
            SnsMethodCalculate.markEndTimeMs("isValid", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
            return z;
        }
        if (this.f315496d.length() > 0) {
            String str2 = this.f315496d;
            int length = str2.length() - 1;
            int i17 = 0;
            boolean z17 = false;
            while (i17 <= length) {
                boolean z18 = o.i(str2.charAt(!z17 ? i17 : length), 32) <= 0;
                if (z17) {
                    if (!z18) {
                        break;
                    }
                    length--;
                } else if (z18) {
                    i17++;
                } else {
                    z17 = true;
                }
            }
            if (!o.b(str2.subSequence(i17, length + 1).toString(), "")) {
                z = true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("isValid", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
        return z;
    }

    public final void g(int i16) {
        SnsMethodCalculate.markStartTimeMs("setContentType", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
        this.f315497e = i16;
        SnsMethodCalculate.markEndTimeMs("setContentType", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
    }

    public final void h(Size size) {
        SnsMethodCalculate.markStartTimeMs("setEmojiSize", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
        o.g(size, "<set-?>");
        this.f315494b = size;
        SnsMethodCalculate.markEndTimeMs("setEmojiSize", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
        IEmojiInfo iEmojiInfo = this.f315493a;
        int iHashCode = (((iEmojiInfo == null ? 0 : iEmojiInfo.hashCode()) * 31) + this.f315494b.hashCode()) * 31;
        String str = this.f315495c;
        int iHashCode2 = ((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f315496d.hashCode()) * 31) + Integer.hashCode(this.f315497e);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
        return iHashCode2;
    }

    public final void i(String str) {
        SnsMethodCalculate.markStartTimeMs("setText", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
        o.g(str, "<set-?>");
        this.f315496d = str;
        SnsMethodCalculate.markEndTimeMs("setText", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
        String str = "SnsCmtPostContentData(emoji=" + this.f315493a + ", emojiSize=" + this.f315494b + ", image=" + this.f315495c + ", text=" + this.f315496d + ", contentType=" + this.f315497e + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
        return str;
    }

    public a() {
        this(null, new Size(0, 0), null, "", 0);
    }
}
