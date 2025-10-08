package sn5;

import java.util.HashSet;
import zn5.r;

/* loaded from: classes14.dex */
public class l extends RuntimeException {

    /* renamed from: d, reason: collision with root package name */
    public final Object f357635d;

    public l(Object obj) {
        String strConcat;
        StringBuilder sb6 = new StringBuilder("OnError while emitting onNext value: ");
        if (obj == null) {
            strConcat = "null";
        } else {
            if (((HashSet) k.f357634a).contains(obj.getClass())) {
                strConcat = obj.toString();
            } else if (obj instanceof String) {
                strConcat = (String) obj;
            } else if (obj instanceof Enum) {
                strConcat = ((Enum) obj).name();
            } else {
                r.f446407e.b().getClass();
                strConcat = obj.getClass().getName().concat(".class");
            }
        }
        sb6.append(strConcat);
        super(sb6.toString());
        this.f357635d = obj;
    }
}
