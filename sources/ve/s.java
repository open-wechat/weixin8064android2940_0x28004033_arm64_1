package ve;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* loaded from: classes12.dex */
public final class s {

    /* renamed from: c */
    public static final n f381206c = new n(null);

    /* renamed from: d */
    public static final wk5.t f381207d = new wk5.t("^[\\da-fA-F]+-[\\da-fA-F]+.*");

    /* renamed from: e */
    public static final wk5.t f381208e = new wk5.t("^\\d+.*");

    /* renamed from: f */
    public static final wk5.t f381209f = new wk5.t("^Name.*");

    /* renamed from: g */
    public static final wk5.t f381210g = new wk5.t("^Size.*");

    /* renamed from: h */
    public static final wk5.t f381211h = new wk5.t("^Pss.*");

    /* renamed from: i */
    public static final wk5.t f381212i = new wk5.t("^Rss.*");

    /* renamed from: j */
    public static final wk5.t f381213j = new wk5.t("^VmFlags.*");

    /* renamed from: k */
    public static final Pattern f381214k = Pattern.compile("\\[.*]");

    /* renamed from: l */
    public static final Pattern f381215l = Pattern.compile("\\d+");

    /* renamed from: a */
    public final InputStream f381216a;

    /* renamed from: b */
    public final ArrayList f381217b;

    public s(InputStream inputStream) {
        kotlin.jvm.internal.o.g(inputStream, "inputStream");
        this.f381216a = inputStream;
        this.f381217b = new ArrayList();
    }
}
