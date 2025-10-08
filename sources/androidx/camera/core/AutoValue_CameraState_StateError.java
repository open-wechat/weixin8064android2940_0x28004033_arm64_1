package androidx.camera.core;

import androidx.camera.core.CameraState;

/* loaded from: classes13.dex */
final class AutoValue_CameraState_StateError extends CameraState.StateError {
    private final Throwable cause;
    private final int code;

    public AutoValue_CameraState_StateError(int i16, Throwable th6) {
        this.code = i16;
        this.cause = th6;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CameraState.StateError)) {
            return false;
        }
        CameraState.StateError stateError = (CameraState.StateError) obj;
        if (this.code == stateError.getCode()) {
            Throwable th6 = this.cause;
            if (th6 == null) {
                if (stateError.getCause() == null) {
                    return true;
                }
            } else if (th6.equals(stateError.getCause())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.CameraState.StateError
    public Throwable getCause() {
        return this.cause;
    }

    @Override // androidx.camera.core.CameraState.StateError
    public int getCode() {
        return this.code;
    }

    public int hashCode() {
        int i16 = (this.code ^ 1000003) * 1000003;
        Throwable th6 = this.cause;
        return i16 ^ (th6 == null ? 0 : th6.hashCode());
    }

    public String toString() {
        return "StateError{code=" + this.code + ", cause=" + this.cause + "}";
    }
}
