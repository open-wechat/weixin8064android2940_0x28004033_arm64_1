package com.facebook.yoga;

/* loaded from: classes15.dex */
public class YogaNative {
    public static native void jni_YGConfigFreeJNI(long j16);

    public static native long jni_YGConfigNewJNI();

    public static native void jni_YGConfigSetExperimentalFeatureEnabledJNI(long j16, int i16, boolean z16);

    public static native void jni_YGConfigSetLoggerJNI(long j16, YogaLogger yogaLogger);

    public static native void jni_YGConfigSetPointScaleFactorJNI(long j16, float f16);

    public static native void jni_YGConfigSetPrintTreeFlagJNI(long j16, boolean z16);

    public static native void jni_YGConfigSetShouldDiffLayoutWithoutLegacyStretchBehaviourJNI(long j16, boolean z16);

    public static native void jni_YGConfigSetUseLegacyStretchBehaviourJNI(long j16, boolean z16);

    public static native void jni_YGConfigSetUseWebDefaultsJNI(long j16, boolean z16);

    public static native void jni_YGNodeCalculateLayoutJNI(long j16, float f16, float f17, long[] jArr, YogaNodeJNIBase[] yogaNodeJNIBaseArr);

    public static native void jni_YGNodeClearChildrenJNI(long j16);

    public static native long jni_YGNodeCloneJNI(long j16);

    public static native void jni_YGNodeCopyStyleJNI(long j16, long j17);

    public static native void jni_YGNodeFreeJNI(long j16);

    public static native void jni_YGNodeInsertChildJNI(long j16, long j17, int i16);

    public static native boolean jni_YGNodeIsDirtyJNI(long j16);

    public static native boolean jni_YGNodeIsReferenceBaselineJNI(long j16);

    public static native void jni_YGNodeMarkDirtyAndPropogateToDescendantsJNI(long j16);

    public static native void jni_YGNodeMarkDirtyJNI(long j16);

    public static native long jni_YGNodeNewJNI();

    public static native long jni_YGNodeNewWithConfigJNI(long j16);

    public static native void jni_YGNodePrintJNI(long j16);

    public static native void jni_YGNodeRemoveChildJNI(long j16, long j17);

    public static native void jni_YGNodeResetJNI(long j16);

    public static native void jni_YGNodeSetHasBaselineFuncJNI(long j16, boolean z16);

    public static native void jni_YGNodeSetHasMeasureFuncJNI(long j16, boolean z16);

    public static native void jni_YGNodeSetIsReferenceBaselineJNI(long j16, boolean z16);

    public static native void jni_YGNodeSetStyleInputsJNI(long j16, float[] fArr, int i16);

    public static native int jni_YGNodeStyleGetAlignContentJNI(long j16);

    public static native int jni_YGNodeStyleGetAlignItemsJNI(long j16);

    public static native int jni_YGNodeStyleGetAlignSelfJNI(long j16);

    public static native float jni_YGNodeStyleGetAspectRatioJNI(long j16);

    public static native float jni_YGNodeStyleGetBorderJNI(long j16, int i16);

    public static native int jni_YGNodeStyleGetDirectionJNI(long j16);

    public static native int jni_YGNodeStyleGetDisplayJNI(long j16);

    public static native long jni_YGNodeStyleGetFlexBasisJNI(long j16);

    public static native int jni_YGNodeStyleGetFlexDirectionJNI(long j16);

    public static native float jni_YGNodeStyleGetFlexGrowJNI(long j16);

    public static native float jni_YGNodeStyleGetFlexJNI(long j16);

    public static native float jni_YGNodeStyleGetFlexShrinkJNI(long j16);

    public static native int jni_YGNodeStyleGetFlexWrapJNI(long j16);

    public static native long jni_YGNodeStyleGetHeightJNI(long j16);

    public static native int jni_YGNodeStyleGetJustifyContentJNI(long j16);

    public static native long jni_YGNodeStyleGetMarginJNI(long j16, int i16);

    public static native long jni_YGNodeStyleGetMaxHeightJNI(long j16);

    public static native long jni_YGNodeStyleGetMaxWidthJNI(long j16);

    public static native long jni_YGNodeStyleGetMinHeightJNI(long j16);

    public static native long jni_YGNodeStyleGetMinWidthJNI(long j16);

    public static native int jni_YGNodeStyleGetOverflowJNI(long j16);

    public static native long jni_YGNodeStyleGetPaddingJNI(long j16, int i16);

    public static native long jni_YGNodeStyleGetPositionJNI(long j16, int i16);

    public static native int jni_YGNodeStyleGetPositionTypeJNI(long j16);

    public static native long jni_YGNodeStyleGetWidthJNI(long j16);

    public static native void jni_YGNodeStyleSetAlignContentJNI(long j16, int i16);

    public static native void jni_YGNodeStyleSetAlignItemsJNI(long j16, int i16);

    public static native void jni_YGNodeStyleSetAlignSelfJNI(long j16, int i16);

    public static native void jni_YGNodeStyleSetAspectRatioJNI(long j16, float f16);

    public static native void jni_YGNodeStyleSetBorderJNI(long j16, int i16, float f16);

    public static native void jni_YGNodeStyleSetDirectionJNI(long j16, int i16);

    public static native void jni_YGNodeStyleSetDisplayJNI(long j16, int i16);

    public static native void jni_YGNodeStyleSetFlexBasisAutoJNI(long j16);

    public static native void jni_YGNodeStyleSetFlexBasisJNI(long j16, float f16);

    public static native void jni_YGNodeStyleSetFlexBasisPercentJNI(long j16, float f16);

    public static native void jni_YGNodeStyleSetFlexDirectionJNI(long j16, int i16);

    public static native void jni_YGNodeStyleSetFlexGrowJNI(long j16, float f16);

    public static native void jni_YGNodeStyleSetFlexJNI(long j16, float f16);

    public static native void jni_YGNodeStyleSetFlexShrinkJNI(long j16, float f16);

    public static native void jni_YGNodeStyleSetFlexWrapJNI(long j16, int i16);

    public static native void jni_YGNodeStyleSetHeightAutoJNI(long j16);

    public static native void jni_YGNodeStyleSetHeightJNI(long j16, float f16);

    public static native void jni_YGNodeStyleSetHeightPercentJNI(long j16, float f16);

    public static native void jni_YGNodeStyleSetJustifyContentJNI(long j16, int i16);

    public static native void jni_YGNodeStyleSetMarginAutoJNI(long j16, int i16);

    public static native void jni_YGNodeStyleSetMarginJNI(long j16, int i16, float f16);

    public static native void jni_YGNodeStyleSetMarginPercentJNI(long j16, int i16, float f16);

    public static native void jni_YGNodeStyleSetMaxHeightJNI(long j16, float f16);

    public static native void jni_YGNodeStyleSetMaxHeightPercentJNI(long j16, float f16);

    public static native void jni_YGNodeStyleSetMaxWidthJNI(long j16, float f16);

    public static native void jni_YGNodeStyleSetMaxWidthPercentJNI(long j16, float f16);

    public static native void jni_YGNodeStyleSetMinHeightJNI(long j16, float f16);

    public static native void jni_YGNodeStyleSetMinHeightPercentJNI(long j16, float f16);

    public static native void jni_YGNodeStyleSetMinWidthJNI(long j16, float f16);

    public static native void jni_YGNodeStyleSetMinWidthPercentJNI(long j16, float f16);

    public static native void jni_YGNodeStyleSetOverflowJNI(long j16, int i16);

    public static native void jni_YGNodeStyleSetPaddingJNI(long j16, int i16, float f16);

    public static native void jni_YGNodeStyleSetPaddingPercentJNI(long j16, int i16, float f16);

    public static native void jni_YGNodeStyleSetPositionJNI(long j16, int i16, float f16);

    public static native void jni_YGNodeStyleSetPositionPercentJNI(long j16, int i16, float f16);

    public static native void jni_YGNodeStyleSetPositionTypeJNI(long j16, int i16);

    public static native void jni_YGNodeStyleSetWidthAutoJNI(long j16);

    public static native void jni_YGNodeStyleSetWidthJNI(long j16, float f16);

    public static native void jni_YGNodeStyleSetWidthPercentJNI(long j16, float f16);

    public static native void jni_YGNodeSwapChildJNI(long j16, long j17, int i16);
}
