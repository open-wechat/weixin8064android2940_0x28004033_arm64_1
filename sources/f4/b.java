package f4;

/* loaded from: classes6.dex */
public abstract class b {
    public static void a(Object obj, StringBuilder sb6) {
        int iLastIndexOf;
        if (obj == null) {
            sb6.append("null");
            return;
        }
        String simpleName = obj.getClass().getSimpleName();
        if (simpleName.length() <= 0 && (iLastIndexOf = (simpleName = obj.getClass().getName()).lastIndexOf(46)) > 0) {
            simpleName = simpleName.substring(iLastIndexOf + 1);
        }
        sb6.append(simpleName);
        sb6.append('{');
        sb6.append(Integer.toHexString(System.identityHashCode(obj)));
    }
}
