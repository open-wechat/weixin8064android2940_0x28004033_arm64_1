package qu1;

import com.tencent.mm.storage.emotion.EmojiIPSetInfo;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class l extends p {

    /* renamed from: a, reason: collision with root package name */
    public final EmojiIPSetInfo f340210a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedList f340211b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(EmojiIPSetInfo info) {
        super(1);
        kotlin.jvm.internal.o.g(info, "info");
        this.f340210a = info;
        this.f340211b = new LinkedList();
    }

    @Override // qu1.i
    public String a() {
        String str = this.f340210a.field_panelUrl;
        return str == null ? "" : str;
    }

    @Override // qu1.i
    public String b() {
        String str = this.f340210a.field_key;
        return str == null ? "" : str;
    }

    @Override // qu1.i
    public String c() {
        StringBuilder sb6 = new StringBuilder();
        String str = this.f340210a.field_title;
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        sb6.append('(');
        sb6.append(this.f340211b.size());
        sb6.append(')');
        return sb6.toString();
    }
}
