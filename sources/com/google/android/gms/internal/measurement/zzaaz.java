package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
final class zzaaz extends zzaay {
    public zzaaz(int i16) {
        super(i16, null);
    }

    @Override // com.google.android.gms.internal.measurement.zzaay
    public final void zzrg() {
        if (!isImmutable()) {
            for (int i16 = 0; i16 < zzuj(); i16++) {
                Map.Entry entryZzah = zzah(i16);
                if (((zzzo) entryZzah.getKey()).zztk()) {
                    entryZzah.setValue(Collections.unmodifiableList((List) entryZzah.getValue()));
                }
            }
            for (Map.Entry entry : zzuk()) {
                if (((zzzo) entry.getKey()).zztk()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.zzrg();
    }
}
