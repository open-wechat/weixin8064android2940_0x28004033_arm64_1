package com.eclipsesource.mmv8;

/* loaded from: classes8.dex */
public interface IV8Tracer {
    public static final IV8Tracer DUMMY = new IV8Tracer() { // from class: com.eclipsesource.mmv8.IV8Tracer.1
        @Override // com.eclipsesource.mmv8.IV8Tracer
        public void beginSection(String str) {
        }

        @Override // com.eclipsesource.mmv8.IV8Tracer
        public void endSection() {
        }
    };

    void beginSection(String str);

    void endSection();
}
