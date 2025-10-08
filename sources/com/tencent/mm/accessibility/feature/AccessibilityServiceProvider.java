package com.tencent.mm.accessibility.feature;

import com.tencent.mm.app.o5;
import cv4.a;
import cv4.b;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum AccessibilityServiceProvider implements q {
    INSTANCE;

    private volatile Object mInstance = null;

    public static final class LazyCache_onProcess {
        static final List<Object> value = Arrays.asList(o5.MATCH_MM, o5.MATCH_TOOLS, o5.MATCH_APPBRAND, o5.MATCH_SUPPORT, o5.MATCH_SWITCH, o5.MATCH_NOSPACE);

        private LazyCache_onProcess() {
        }
    }

    AccessibilityServiceProvider() {
    }

    private AccessibilityService create() {
        return new AccessibilityService();
    }

    public String getExtensionQualifierClassName() {
        return b.class.getName();
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return LazyCache_onProcess.value;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, a.ASYNC);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    public void reset() {
        if (this.mInstance != null) {
            synchronized (this) {
                if (this.mInstance != null) {
                    this.mInstance = null;
                }
            }
        }
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(AccessibilityService.class.getName());
    }

    @Override // zq.q
    public AccessibilityService get() {
        Object objCreate = this.mInstance;
        if (objCreate == null) {
            synchronized (this) {
                objCreate = this.mInstance;
                if (objCreate == null) {
                    objCreate = create();
                    this.mInstance = objCreate;
                }
            }
        }
        return (AccessibilityService) objCreate;
    }
}
