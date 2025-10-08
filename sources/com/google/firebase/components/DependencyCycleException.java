package com.google.firebase.components;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes11.dex */
public class DependencyCycleException extends DependencyException {
    /* JADX WARN: Illegal instructions before constructor call */
    public DependencyCycleException(List<Component<?>> list) {
        String strValueOf = String.valueOf(Arrays.toString(list.toArray()));
        super(strValueOf.length() != 0 ? "Dependency cycle detected: ".concat(strValueOf) : new String("Dependency cycle detected: "));
    }
}
