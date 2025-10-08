package com.google.android.flexbox;

import android.view.View;
import java.util.List;

/* loaded from: classes12.dex */
public interface a {
    void b(View view, int i16, int i17, b bVar);

    View c(int i16);

    int d(int i16, int i17, int i18);

    int e(View view);

    View f(int i16);

    int g(View view, int i16, int i17);

    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List getFlexLinesInternal();

    int getFlexWrap();

    int getLargestMainSize();

    int getMaxLine();

    int getPaddingBottom();

    int getPaddingEnd();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingStart();

    int getPaddingTop();

    int getSumOfCrossSize();

    int i(int i16, int i17, int i18);

    void j(b bVar);

    void k(int i16, View view);

    boolean l();

    void setFlexLines(List list);
}
