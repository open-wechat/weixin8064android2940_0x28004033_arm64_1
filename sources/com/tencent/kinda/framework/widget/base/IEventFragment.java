package com.tencent.kinda.framework.widget.base;

/* loaded from: classes10.dex */
public interface IEventFragment {
    boolean addFragment(BaseFragment baseFragment);

    void fixOnResume(BaseFragment baseFragment);

    boolean popFragment(BaseFragment baseFragment);

    boolean removeModal(BaseFragment baseFragment);
}
