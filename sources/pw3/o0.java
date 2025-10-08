package pw3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.concurrent.ConcurrentHashMap;
import wq4.mv5;

/* loaded from: classes4.dex */
public class o0 {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f331537a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f331538b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f331539c = new ConcurrentHashMap();

    public CharSequence a(mv5 mv5Var) {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.data.SnsCommentData");
        CharSequence charSequence = (CharSequence) this.f331537a.get(mv5Var.f405210m + "-" + mv5Var.f405215r + "-" + mv5Var.f405208h);
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.data.SnsCommentData");
        return charSequence;
    }

    public String b(mv5 mv5Var) {
        SnsMethodCalculate.markStartTimeMs("getEmojiMd5", "com.tencent.mm.plugin.sns.data.SnsCommentData");
        String str = (String) this.f331538b.get(mv5Var.f405210m + "-" + mv5Var.f405215r + "-" + mv5Var.f405208h);
        SnsMethodCalculate.markEndTimeMs("getEmojiMd5", "com.tencent.mm.plugin.sns.data.SnsCommentData");
        return str;
    }

    public CharSequence c(mv5 mv5Var) {
        SnsMethodCalculate.markStartTimeMs("getShortComment", "com.tencent.mm.plugin.sns.data.SnsCommentData");
        CharSequence charSequence = (CharSequence) this.f331539c.get(mv5Var.f405210m + "-" + mv5Var.f405215r + "-" + mv5Var.f405208h);
        SnsMethodCalculate.markEndTimeMs("getShortComment", "com.tencent.mm.plugin.sns.data.SnsCommentData");
        return charSequence;
    }

    public void d(mv5 mv5Var, CharSequence charSequence) {
        SnsMethodCalculate.markStartTimeMs("put", "com.tencent.mm.plugin.sns.data.SnsCommentData");
        this.f331537a.put(mv5Var.f405210m + "-" + mv5Var.f405215r + "-" + mv5Var.f405208h, charSequence);
        SnsMethodCalculate.markEndTimeMs("put", "com.tencent.mm.plugin.sns.data.SnsCommentData");
    }

    public void e(mv5 mv5Var, String str) {
        SnsMethodCalculate.markStartTimeMs("putEmojiMd5", "com.tencent.mm.plugin.sns.data.SnsCommentData");
        this.f331538b.put(mv5Var.f405210m + "-" + mv5Var.f405215r + "-" + mv5Var.f405208h, str);
        SnsMethodCalculate.markEndTimeMs("putEmojiMd5", "com.tencent.mm.plugin.sns.data.SnsCommentData");
    }

    public void f(mv5 mv5Var, CharSequence charSequence) {
        SnsMethodCalculate.markStartTimeMs("putShortComment", "com.tencent.mm.plugin.sns.data.SnsCommentData");
        this.f331539c.put(mv5Var.f405210m + "-" + mv5Var.f405215r + "-" + mv5Var.f405208h, charSequence);
        SnsMethodCalculate.markEndTimeMs("putShortComment", "com.tencent.mm.plugin.sns.data.SnsCommentData");
    }
}
