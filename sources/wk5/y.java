package wk5;

/* loaded from: classes12.dex */
public abstract class y {
    public static final void a(Appendable appendable, Object obj, di5.l lVar) {
        kotlin.jvm.internal.o.g(appendable, "<this>");
        if (lVar != null) {
            appendable.append((CharSequence) lVar.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            appendable.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            appendable.append(((Character) obj).charValue());
        } else {
            appendable.append(String.valueOf(obj));
        }
    }
}
