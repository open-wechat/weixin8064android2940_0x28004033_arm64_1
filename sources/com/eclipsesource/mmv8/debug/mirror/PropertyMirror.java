package com.eclipsesource.mmv8.debug.mirror;

import com.eclipsesource.mmv8.V8Object;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes8.dex */
public class PropertyMirror extends Mirror {
    public PropertyMirror(V8Object v8Object) {
        super(v8Object);
    }

    public String getName() {
        return this.v8Object.executeStringFunction(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, null);
    }

    public Mirror getValue() {
        V8Object v8ObjectExecuteObjectFunction = this.v8Object.executeObjectFunction("value", null);
        try {
            return Mirror.createMirror(v8ObjectExecuteObjectFunction);
        } finally {
            v8ObjectExecuteObjectFunction.release();
        }
    }

    @Override // com.eclipsesource.mmv8.debug.mirror.Mirror
    public boolean isProperty() {
        return true;
    }
}
