package com.facebook.yoga.android;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.yoga.YogaAlign;
import com.facebook.yoga.YogaDirection;
import com.facebook.yoga.YogaDisplay;
import com.facebook.yoga.YogaEdge;
import com.facebook.yoga.YogaFlexDirection;
import com.facebook.yoga.YogaJustify;
import com.facebook.yoga.YogaMeasureFunction;
import com.facebook.yoga.YogaMeasureMode;
import com.facebook.yoga.YogaMeasureOutput;
import com.facebook.yoga.YogaNode;
import com.facebook.yoga.YogaNodeFactory;
import com.facebook.yoga.YogaOverflow;
import com.facebook.yoga.YogaPositionType;
import com.facebook.yoga.YogaWrap;
import com.tencent.kinda.R;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes15.dex */
public class YogaLayout extends ViewGroup {
    private final YogaNode mYogaNode;
    private final Map<View, YogaNode> mYogaNodes;

    /* loaded from: classes12.dex */
    public static class ViewMeasureFunction implements YogaMeasureFunction {
        private int viewMeasureSpecFromYogaMeasureMode(YogaMeasureMode yogaMeasureMode) {
            if (yogaMeasureMode == YogaMeasureMode.AT_MOST) {
                return Integer.MIN_VALUE;
            }
            return yogaMeasureMode == YogaMeasureMode.EXACTLY ? 1073741824 : 0;
        }

        @Override // com.facebook.yoga.YogaMeasureFunction
        public long measure(YogaNode yogaNode, float f16, YogaMeasureMode yogaMeasureMode, float f17, YogaMeasureMode yogaMeasureMode2) {
            View view = (View) yogaNode.getData();
            if (view == null || (view instanceof YogaLayout)) {
                return YogaMeasureOutput.make(0, 0);
            }
            view.measure(View.MeasureSpec.makeMeasureSpec((int) f16, viewMeasureSpecFromYogaMeasureMode(yogaMeasureMode)), View.MeasureSpec.makeMeasureSpec((int) f17, viewMeasureSpecFromYogaMeasureMode(yogaMeasureMode2)));
            return YogaMeasureOutput.make(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    public YogaLayout(Context context) {
        this(context, null, 0);
    }

    public static void applyLayoutParams(LayoutParams layoutParams, YogaNode yogaNode, View view) throws NumberFormatException {
        if (view.getResources().getConfiguration().getLayoutDirection() == 1) {
            yogaNode.setDirection(YogaDirection.RTL);
        }
        Drawable background = view.getBackground();
        if (background != null) {
            if (background.getPadding(new Rect())) {
                yogaNode.setPadding(YogaEdge.LEFT, r0.left);
                yogaNode.setPadding(YogaEdge.TOP, r0.top);
                yogaNode.setPadding(YogaEdge.RIGHT, r0.right);
                yogaNode.setPadding(YogaEdge.BOTTOM, r0.bottom);
            }
        }
        for (int i16 = 0; i16 < layoutParams.numericAttributes.size(); i16++) {
            int iKeyAt = layoutParams.numericAttributes.keyAt(i16);
            float fFloatValue = layoutParams.numericAttributes.valueAt(i16).floatValue();
            if (iKeyAt == R.styleable.yoga_yg_alignContent) {
                yogaNode.setAlignContent(YogaAlign.fromInt(Math.round(fFloatValue)));
            } else if (iKeyAt == R.styleable.yoga_yg_alignItems) {
                yogaNode.setAlignItems(YogaAlign.fromInt(Math.round(fFloatValue)));
            } else if (iKeyAt == R.styleable.yoga_yg_alignSelf) {
                yogaNode.setAlignSelf(YogaAlign.fromInt(Math.round(fFloatValue)));
            } else if (iKeyAt == R.styleable.yoga_yg_aspectRatio) {
                yogaNode.setAspectRatio(fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_borderLeft) {
                yogaNode.setBorder(YogaEdge.LEFT, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_borderTop) {
                yogaNode.setBorder(YogaEdge.TOP, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_borderRight) {
                yogaNode.setBorder(YogaEdge.RIGHT, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_borderBottom) {
                yogaNode.setBorder(YogaEdge.BOTTOM, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_borderStart) {
                yogaNode.setBorder(YogaEdge.START, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_borderEnd) {
                yogaNode.setBorder(YogaEdge.END, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_borderHorizontal) {
                yogaNode.setBorder(YogaEdge.HORIZONTAL, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_borderVertical) {
                yogaNode.setBorder(YogaEdge.VERTICAL, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_borderAll) {
                yogaNode.setBorder(YogaEdge.ALL, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_direction) {
                yogaNode.setDirection(YogaDirection.fromInt(Math.round(fFloatValue)));
            } else if (iKeyAt == R.styleable.yoga_yg_display) {
                yogaNode.setDisplay(YogaDisplay.fromInt(Math.round(fFloatValue)));
            } else if (iKeyAt == R.styleable.yoga_yg_flex) {
                yogaNode.setFlex(fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_flexBasis) {
                yogaNode.setFlexBasis(fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_flexDirection) {
                yogaNode.setFlexDirection(YogaFlexDirection.fromInt(Math.round(fFloatValue)));
            } else if (iKeyAt == R.styleable.yoga_yg_flexGrow) {
                yogaNode.setFlexGrow(fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_flexShrink) {
                yogaNode.setFlexShrink(fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_height) {
                yogaNode.setHeight(fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_marginLeft) {
                yogaNode.setMargin(YogaEdge.LEFT, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_justifyContent) {
                yogaNode.setJustifyContent(YogaJustify.fromInt(Math.round(fFloatValue)));
            } else if (iKeyAt == R.styleable.yoga_yg_marginTop) {
                yogaNode.setMargin(YogaEdge.TOP, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_marginRight) {
                yogaNode.setMargin(YogaEdge.RIGHT, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_marginBottom) {
                yogaNode.setMargin(YogaEdge.BOTTOM, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_marginStart) {
                yogaNode.setMargin(YogaEdge.START, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_marginEnd) {
                yogaNode.setMargin(YogaEdge.END, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_marginHorizontal) {
                yogaNode.setMargin(YogaEdge.HORIZONTAL, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_marginVertical) {
                yogaNode.setMargin(YogaEdge.VERTICAL, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_marginAll) {
                yogaNode.setMargin(YogaEdge.ALL, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_maxHeight) {
                yogaNode.setMaxHeight(fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_maxWidth) {
                yogaNode.setMaxWidth(fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_minHeight) {
                yogaNode.setMinHeight(fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_minWidth) {
                yogaNode.setMinWidth(fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_overflow) {
                yogaNode.setOverflow(YogaOverflow.fromInt(Math.round(fFloatValue)));
            } else if (iKeyAt == R.styleable.yoga_yg_paddingLeft) {
                yogaNode.setPadding(YogaEdge.LEFT, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_paddingTop) {
                yogaNode.setPadding(YogaEdge.TOP, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_paddingRight) {
                yogaNode.setPadding(YogaEdge.RIGHT, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_paddingBottom) {
                yogaNode.setPadding(YogaEdge.BOTTOM, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_paddingStart) {
                yogaNode.setPadding(YogaEdge.START, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_paddingEnd) {
                yogaNode.setPadding(YogaEdge.END, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_paddingHorizontal) {
                yogaNode.setPadding(YogaEdge.HORIZONTAL, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_paddingVertical) {
                yogaNode.setPadding(YogaEdge.VERTICAL, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_paddingAll) {
                yogaNode.setPadding(YogaEdge.ALL, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_positionLeft) {
                yogaNode.setPosition(YogaEdge.LEFT, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_positionTop) {
                yogaNode.setPosition(YogaEdge.TOP, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_positionRight) {
                yogaNode.setPosition(YogaEdge.RIGHT, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_positionBottom) {
                yogaNode.setPosition(YogaEdge.BOTTOM, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_positionStart) {
                yogaNode.setPosition(YogaEdge.START, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_positionEnd) {
                yogaNode.setPosition(YogaEdge.END, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_positionHorizontal) {
                yogaNode.setPosition(YogaEdge.HORIZONTAL, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_positionVertical) {
                yogaNode.setPosition(YogaEdge.VERTICAL, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_positionAll) {
                yogaNode.setPosition(YogaEdge.ALL, fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_positionType) {
                yogaNode.setPositionType(YogaPositionType.fromInt(Math.round(fFloatValue)));
            } else if (iKeyAt == R.styleable.yoga_yg_width) {
                yogaNode.setWidth(fFloatValue);
            } else if (iKeyAt == R.styleable.yoga_yg_wrap) {
                yogaNode.setWrap(YogaWrap.fromInt(Math.round(fFloatValue)));
            }
        }
        for (int i17 = 0; i17 < layoutParams.stringAttributes.size(); i17++) {
            int iKeyAt2 = layoutParams.stringAttributes.keyAt(i17);
            String strValueAt = layoutParams.stringAttributes.valueAt(i17);
            if (strValueAt.equals("auto")) {
                if (iKeyAt2 == R.styleable.yoga_yg_marginLeft) {
                    yogaNode.setMarginAuto(YogaEdge.LEFT);
                } else if (iKeyAt2 == R.styleable.yoga_yg_marginTop) {
                    yogaNode.setMarginAuto(YogaEdge.TOP);
                } else if (iKeyAt2 == R.styleable.yoga_yg_marginRight) {
                    yogaNode.setMarginAuto(YogaEdge.RIGHT);
                } else if (iKeyAt2 == R.styleable.yoga_yg_marginBottom) {
                    yogaNode.setMarginAuto(YogaEdge.BOTTOM);
                } else if (iKeyAt2 == R.styleable.yoga_yg_marginStart) {
                    yogaNode.setMarginAuto(YogaEdge.START);
                } else if (iKeyAt2 == R.styleable.yoga_yg_marginEnd) {
                    yogaNode.setMarginAuto(YogaEdge.END);
                } else if (iKeyAt2 == R.styleable.yoga_yg_marginHorizontal) {
                    yogaNode.setMarginAuto(YogaEdge.HORIZONTAL);
                } else if (iKeyAt2 == R.styleable.yoga_yg_marginVertical) {
                    yogaNode.setMarginAuto(YogaEdge.VERTICAL);
                } else if (iKeyAt2 == R.styleable.yoga_yg_marginAll) {
                    yogaNode.setMarginAuto(YogaEdge.ALL);
                }
            }
            if (strValueAt.endsWith("%")) {
                float f16 = Float.parseFloat(strValueAt.substring(0, strValueAt.length() - 1));
                if (iKeyAt2 == R.styleable.yoga_yg_flexBasis) {
                    yogaNode.setFlexBasisPercent(f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_height) {
                    yogaNode.setHeightPercent(f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_marginLeft) {
                    yogaNode.setMarginPercent(YogaEdge.LEFT, f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_marginTop) {
                    yogaNode.setMarginPercent(YogaEdge.TOP, f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_marginRight) {
                    yogaNode.setMarginPercent(YogaEdge.RIGHT, f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_marginBottom) {
                    yogaNode.setMarginPercent(YogaEdge.BOTTOM, f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_marginStart) {
                    yogaNode.setMarginPercent(YogaEdge.START, f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_marginEnd) {
                    yogaNode.setMarginPercent(YogaEdge.END, f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_marginHorizontal) {
                    yogaNode.setMarginPercent(YogaEdge.HORIZONTAL, f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_marginVertical) {
                    yogaNode.setMarginPercent(YogaEdge.VERTICAL, f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_marginAll) {
                    yogaNode.setMarginPercent(YogaEdge.ALL, f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_maxHeight) {
                    yogaNode.setMaxHeightPercent(f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_maxWidth) {
                    yogaNode.setMaxWidthPercent(f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_minHeight) {
                    yogaNode.setMinHeightPercent(f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_minWidth) {
                    yogaNode.setMinWidthPercent(f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_paddingLeft) {
                    yogaNode.setPaddingPercent(YogaEdge.LEFT, f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_paddingTop) {
                    yogaNode.setPaddingPercent(YogaEdge.TOP, f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_paddingRight) {
                    yogaNode.setPaddingPercent(YogaEdge.RIGHT, f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_paddingBottom) {
                    yogaNode.setPaddingPercent(YogaEdge.BOTTOM, f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_paddingStart) {
                    yogaNode.setPaddingPercent(YogaEdge.START, f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_paddingEnd) {
                    yogaNode.setPaddingPercent(YogaEdge.END, f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_paddingHorizontal) {
                    yogaNode.setPaddingPercent(YogaEdge.HORIZONTAL, f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_paddingVertical) {
                    yogaNode.setPaddingPercent(YogaEdge.VERTICAL, f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_paddingAll) {
                    yogaNode.setPaddingPercent(YogaEdge.ALL, f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_positionLeft) {
                    yogaNode.setPositionPercent(YogaEdge.LEFT, f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_positionTop) {
                    yogaNode.setPositionPercent(YogaEdge.TOP, f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_positionRight) {
                    yogaNode.setPositionPercent(YogaEdge.RIGHT, f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_positionBottom) {
                    yogaNode.setPositionPercent(YogaEdge.BOTTOM, f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_positionStart) {
                    yogaNode.setPositionPercent(YogaEdge.START, f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_positionEnd) {
                    yogaNode.setPositionPercent(YogaEdge.END, f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_positionHorizontal) {
                    yogaNode.setPositionPercent(YogaEdge.HORIZONTAL, f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_positionVertical) {
                    yogaNode.setPositionPercent(YogaEdge.VERTICAL, f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_positionAll) {
                    yogaNode.setPositionPercent(YogaEdge.ALL, f16);
                } else if (iKeyAt2 == R.styleable.yoga_yg_width) {
                    yogaNode.setWidthPercent(f16);
                }
            }
        }
    }

    private void applyLayoutRecursive(YogaNode yogaNode, float f16, float f17) {
        View view = (View) yogaNode.getData();
        if (view != null && view != this) {
            if (view.getVisibility() == 8) {
                return;
            }
            int iRound = Math.round(yogaNode.getLayoutX() + f16);
            int iRound2 = Math.round(yogaNode.getLayoutY() + f17);
            view.measure(View.MeasureSpec.makeMeasureSpec(Math.round(yogaNode.getLayoutWidth()), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.round(yogaNode.getLayoutHeight()), 1073741824));
            view.layout(iRound, iRound2, view.getMeasuredWidth() + iRound, view.getMeasuredHeight() + iRound2);
        }
        int childCount = yogaNode.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            if (equals(view)) {
                applyLayoutRecursive(yogaNode.getChildAt(i16), f16, f17);
            } else if (!(view instanceof YogaLayout)) {
                applyLayoutRecursive(yogaNode.getChildAt(i16), yogaNode.getLayoutX() + f16, yogaNode.getLayoutY() + f17);
            }
        }
    }

    private void createLayout(int i16, int i17) {
        int size = View.MeasureSpec.getSize(i16);
        int size2 = View.MeasureSpec.getSize(i17);
        int mode = View.MeasureSpec.getMode(i16);
        int mode2 = View.MeasureSpec.getMode(i17);
        if (mode2 == 1073741824) {
            this.mYogaNode.setHeight(size2);
        }
        if (mode == 1073741824) {
            this.mYogaNode.setWidth(size);
        }
        if (mode2 == Integer.MIN_VALUE) {
            this.mYogaNode.setMaxHeight(size2);
        }
        if (mode == Integer.MIN_VALUE) {
            this.mYogaNode.setMaxWidth(size);
        }
        if (mode2 == 0) {
            this.mYogaNode.setHeightAuto();
        }
        this.mYogaNode.calculateLayout(Float.NaN, Float.NaN);
    }

    private void removeViewFromYogaTree(View view, boolean z16) {
        YogaNode yogaNode = this.mYogaNodes.get(view);
        if (yogaNode == null) {
            return;
        }
        YogaNode owner = yogaNode.getOwner();
        int i16 = 0;
        while (true) {
            if (i16 >= owner.getChildCount()) {
                break;
            }
            if (owner.getChildAt(i16).equals(yogaNode)) {
                owner.removeChildAt(i16);
                break;
            }
            i16++;
        }
        yogaNode.setData(null);
        this.mYogaNodes.remove(view);
        if (z16) {
            this.mYogaNode.calculateLayout(Float.NaN, Float.NaN);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i16, ViewGroup.LayoutParams layoutParams) throws NumberFormatException {
        YogaNode yogaNodeCreate;
        this.mYogaNode.setMeasureFunction(null);
        if (view instanceof VirtualYogaLayout) {
            VirtualYogaLayout virtualYogaLayout = (VirtualYogaLayout) view;
            virtualYogaLayout.transferChildren(this);
            YogaNode yogaNode = virtualYogaLayout.getYogaNode();
            YogaNode yogaNode2 = this.mYogaNode;
            yogaNode2.addChildAt(yogaNode, yogaNode2.getChildCount());
            return;
        }
        super.addView(view, i16, layoutParams);
        if (this.mYogaNodes.containsKey(view)) {
            return;
        }
        if (view instanceof YogaLayout) {
            yogaNodeCreate = ((YogaLayout) view).getYogaNode();
        } else {
            yogaNodeCreate = this.mYogaNodes.containsKey(view) ? this.mYogaNodes.get(view) : YogaNodeFactory.create();
            yogaNodeCreate.setData(view);
            yogaNodeCreate.setMeasureFunction(new ViewMeasureFunction());
        }
        applyLayoutParams((LayoutParams) view.getLayoutParams(), yogaNodeCreate, view);
        this.mYogaNodes.put(view, yogaNodeCreate);
        YogaNode yogaNode3 = this.mYogaNode;
        yogaNode3.addChildAt(yogaNodeCreate, yogaNode3.getChildCount());
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public YogaNode getYogaNode() {
        return this.mYogaNode;
    }

    public YogaNode getYogaNodeForView(View view) {
        return this.mYogaNodes.get(view);
    }

    public void invalidate(View view) {
        if (this.mYogaNodes.containsKey(view)) {
            this.mYogaNodes.get(view).dirty();
            return;
        }
        int childCount = this.mYogaNode.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            YogaNode childAt = this.mYogaNode.getChildAt(i16);
            if (childAt.getData() instanceof YogaLayout) {
                ((YogaLayout) childAt.getData()).invalidate(view);
            }
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        if (!(getParent() instanceof YogaLayout)) {
            createLayout(View.MeasureSpec.makeMeasureSpec(i18 - i16, 1073741824), View.MeasureSpec.makeMeasureSpec(i19 - i17, 1073741824));
        }
        applyLayoutRecursive(this.mYogaNode, 0.0f, 0.0f);
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        if (!(getParent() instanceof YogaLayout)) {
            createLayout(i16, i17);
        }
        setMeasuredDimension(Math.round(this.mYogaNode.getLayoutWidth()), Math.round(this.mYogaNode.getLayoutHeight()));
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            removeViewFromYogaTree(getChildAt(i16), false);
        }
        super.removeAllViews();
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            removeViewFromYogaTree(getChildAt(i16), true);
        }
        super.removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        removeViewFromYogaTree(view, false);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i16) {
        removeViewFromYogaTree(getChildAt(i16), false);
        super.removeViewAt(i16);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
        removeViewFromYogaTree(view, true);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int i16, int i17) {
        for (int i18 = i16; i18 < i16 + i17; i18++) {
            removeViewFromYogaTree(getChildAt(i18), false);
        }
        super.removeViews(i16, i17);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int i16, int i17) {
        for (int i18 = i16; i18 < i16 + i17; i18++) {
            removeViewFromYogaTree(getChildAt(i18), true);
        }
        super.removeViewsInLayout(i16, i17);
    }

    public YogaLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public YogaLayout(Context context, AttributeSet attributeSet, int i16) throws NumberFormatException {
        LayoutParams layoutParams;
        super(context, attributeSet, i16);
        YogaNode yogaNodeCreate = YogaNodeFactory.create();
        this.mYogaNode = yogaNodeCreate;
        this.mYogaNodes = new HashMap();
        yogaNodeCreate.setData(this);
        yogaNodeCreate.setMeasureFunction(new ViewMeasureFunction());
        if (attributeSet != null) {
            layoutParams = new LayoutParams(context, attributeSet);
        } else {
            layoutParams = (LayoutParams) generateDefaultLayoutParams();
        }
        applyLayoutParams(layoutParams, yogaNodeCreate, this);
    }

    /* loaded from: classes12.dex */
    public static class LayoutParams extends ViewGroup.LayoutParams {
        SparseArray<Float> numericAttributes;
        SparseArray<String> stringAttributes;

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            if (layoutParams instanceof LayoutParams) {
                LayoutParams layoutParams2 = (LayoutParams) layoutParams;
                this.numericAttributes = layoutParams2.numericAttributes.clone();
                this.stringAttributes = layoutParams2.stringAttributes.clone();
                return;
            }
            this.numericAttributes = new SparseArray<>();
            this.stringAttributes = new SparseArray<>();
            if (layoutParams.width >= 0) {
                this.numericAttributes.put(R.styleable.yoga_yg_width, Float.valueOf(((ViewGroup.LayoutParams) this).width));
            }
            if (layoutParams.height >= 0) {
                this.numericAttributes.put(R.styleable.yoga_yg_height, Float.valueOf(((ViewGroup.LayoutParams) this).height));
            }
        }

        public LayoutParams(int i16, int i17) {
            super(i16, i17);
            this.numericAttributes = new SparseArray<>();
            this.stringAttributes = new SparseArray<>();
            if (i16 >= 0) {
                this.numericAttributes.put(R.styleable.yoga_yg_width, Float.valueOf(i16));
            }
            if (i17 >= 0) {
                this.numericAttributes.put(R.styleable.yoga_yg_height, Float.valueOf(i17));
            }
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.numericAttributes = new SparseArray<>();
            this.stringAttributes = new SparseArray<>();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.yoga);
            int i16 = ((ViewGroup.LayoutParams) this).width;
            if (i16 >= 0) {
                this.numericAttributes.put(R.styleable.yoga_yg_width, Float.valueOf(i16));
            }
            int i17 = ((ViewGroup.LayoutParams) this).height;
            if (i17 >= 0) {
                this.numericAttributes.put(R.styleable.yoga_yg_height, Float.valueOf(i17));
            }
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i18 = 0; i18 < indexCount; i18++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i18);
                TypedValue typedValue = new TypedValue();
                typedArrayObtainStyledAttributes.getValue(index, typedValue);
                int i19 = typedValue.type;
                if (i19 == 5) {
                    this.numericAttributes.put(index, Float.valueOf(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0)));
                } else if (i19 == 3) {
                    this.stringAttributes.put(index, typedArrayObtainStyledAttributes.getString(index));
                } else {
                    this.numericAttributes.put(index, Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, 0.0f)));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void addView(View view, YogaNode yogaNode) {
        this.mYogaNode.setMeasureFunction(null);
        if (!(view instanceof YogaLayout)) {
            yogaNode.setData(view);
            yogaNode.setMeasureFunction(new ViewMeasureFunction());
        }
        this.mYogaNodes.put(view, yogaNode);
        YogaNode yogaNode2 = this.mYogaNode;
        yogaNode2.addChildAt(yogaNode, yogaNode2.getChildCount());
        super.addView(view, getChildCount(), new LayoutParams(-1, -1));
    }
}
