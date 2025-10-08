package ki5;

import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public interface c extends b {
    Object call(Object... objArr);

    Object callBy(Map map);

    String getName();

    List getParameters();

    w getReturnType();

    List getTypeParameters();

    b0 getVisibility();

    boolean isAbstract();

    boolean isFinal();

    boolean isOpen();

    boolean isSuspend();
}
