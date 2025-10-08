package com.tencent.mm.accessibility.feature;

import av4.a;
import com.tencent.mm.app.o5;
import com.tencent.mm.autogen.events.ReportScreenRecordInfoEvent;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum AccStaticReportDisplayListenerProvider implements q {
    INSTANCE;

    private volatile Object mInstance = null;

    public static final class LazyCache_onProcess {
        static final List<Object> value = Arrays.asList(o5.MATCH_PUSH);

        private LazyCache_onProcess() {
        }
    }

    AccStaticReportDisplayListenerProvider() {
    }

    private AccStaticReportDisplayListener create() {
        return new AccStaticReportDisplayListener();
    }

    public String getExtensionQualifierClassName() {
        return a.class.getName();
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return LazyCache_onProcess.value;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, ReportScreenRecordInfoEvent.class);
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
        return "provider ".concat(AccStaticReportDisplayListener.class.getName());
    }

    @Override // zq.q
    public AccStaticReportDisplayListener get() {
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
        return (AccStaticReportDisplayListener) objCreate;
    }
}
