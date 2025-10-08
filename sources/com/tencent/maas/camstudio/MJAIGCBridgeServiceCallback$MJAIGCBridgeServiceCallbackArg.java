package com.tencent.maas.camstudio;

import com.tencent.maas.internal.NativeCallbackManager;

/* loaded from: classes6.dex */
public class MJAIGCBridgeServiceCallback$MJAIGCBridgeServiceCallbackArg extends NativeCallbackManager.CallbackArgs {

    public static class OnCancelArg extends MJAIGCBridgeServiceCallback$MJAIGCBridgeServiceCallbackArg {
        public final MJAIGCTaskInfo taskInfo;

        public OnCancelArg(MJAIGCTaskInfo mJAIGCTaskInfo) {
            this.taskInfo = mJAIGCTaskInfo;
        }
    }

    public static class OnQueryArg extends MJAIGCBridgeServiceCallback$MJAIGCBridgeServiceCallbackArg {
        public final MJAIGCTaskInfo taskInfo;

        public OnQueryArg(MJAIGCTaskInfo mJAIGCTaskInfo) {
            this.taskInfo = mJAIGCTaskInfo;
        }
    }

    public static class OnSubmitArg extends MJAIGCBridgeServiceCallback$MJAIGCBridgeServiceCallbackArg {
        public final MJAIGCSubmitRequest request;

        public OnSubmitArg(MJAIGCSubmitRequest mJAIGCSubmitRequest) {
            this.request = mJAIGCSubmitRequest;
        }
    }
}
