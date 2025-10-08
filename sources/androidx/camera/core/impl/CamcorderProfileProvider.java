package androidx.camera.core.impl;

/* loaded from: classes14.dex */
public interface CamcorderProfileProvider {
    public static final CamcorderProfileProvider EMPTY = new CamcorderProfileProvider() { // from class: androidx.camera.core.impl.CamcorderProfileProvider.1
        @Override // androidx.camera.core.impl.CamcorderProfileProvider
        public CamcorderProfileProxy get(int i16) {
            return null;
        }

        @Override // androidx.camera.core.impl.CamcorderProfileProvider
        public boolean hasProfile(int i16) {
            return false;
        }
    };

    CamcorderProfileProxy get(int i16);

    boolean hasProfile(int i16);
}
