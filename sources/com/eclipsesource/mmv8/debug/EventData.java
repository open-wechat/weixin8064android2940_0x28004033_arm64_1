package com.eclipsesource.mmv8.debug;

import com.eclipsesource.mmv8.Releasable;
import com.eclipsesource.mmv8.V8Object;

/* loaded from: classes8.dex */
public class EventData implements Releasable {
    protected V8Object v8Object;

    public EventData(V8Object v8Object) {
        this.v8Object = v8Object.twin();
    }

    @Override // com.eclipsesource.mmv8.Releasable
    public void release() {
        if (this.v8Object.isReleased()) {
            return;
        }
        this.v8Object.release();
    }
}
