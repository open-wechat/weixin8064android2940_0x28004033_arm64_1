package com.tencent.mm.accessibility;

/* loaded from: classes14.dex */
public class AccessibilityIdNotFoundException extends AccessibilityCaptureNotSupportException {
    public AccessibilityIdNotFoundException() {
        super("Unable to find accessibility id");
    }

    public AccessibilityIdNotFoundException(String str) {
        super(str);
    }

    public AccessibilityIdNotFoundException(Throwable th6) {
        super("Unable to find accessibility id", th6);
    }

    public AccessibilityIdNotFoundException(String str, Throwable th6) {
        super(str, th6);
    }
}
